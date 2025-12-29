package com.giliebasta.motivational

import android.Manifest
import android.app.TimePickerDialog
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.work.*
import com.google.android.material.switchmaterial.SwitchMaterial
import android.widget.Button
import android.widget.TextView
import java.util.*
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    private lateinit var switchNotifications: SwitchMaterial
    private lateinit var buttonSetTime: Button
    private lateinit var buttonTest: Button
    private lateinit var timeText: TextView
    private lateinit var prefs: android.content.SharedPreferences

    companion object {
        private const val PREFS_NAME = "MotivationalPrefs"
        private const val KEY_ENABLED = "notifications_enabled"
        private const val KEY_HOUR = "notification_hour"
        private const val KEY_MINUTE = "notification_minute"
        private const val PERMISSION_REQUEST_CODE = 100
        private const val DEFAULT_HOUR = 8
        private const val DEFAULT_MINUTE = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        initializeViews()
        loadSettings()
        setupListeners()
        requestNotificationPermission()
    }

    private fun initializeViews() {
        switchNotifications = findViewById(R.id.switchNotifications)
        buttonSetTime = findViewById(R.id.buttonSetTime)
        buttonTest = findViewById(R.id.buttonTest)
        timeText = findViewById(R.id.timeText)
    }

    private fun loadSettings() {
        val enabled = prefs.getBoolean(KEY_ENABLED, false)
        val hour = prefs.getInt(KEY_HOUR, DEFAULT_HOUR)
        val minute = prefs.getInt(KEY_MINUTE, DEFAULT_MINUTE)

        switchNotifications.isChecked = enabled
        updateTimeText(hour, minute)
    }

    private fun setupListeners() {
        switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean(KEY_ENABLED, isChecked).apply()

            if (isChecked) {
                scheduleNotifications()
                Toast.makeText(this, R.string.notifications_enabled, Toast.LENGTH_SHORT).show()
            } else {
                cancelNotifications()
                Toast.makeText(this, R.string.notifications_disabled, Toast.LENGTH_SHORT).show()
            }
        }

        buttonSetTime.setOnClickListener {
            showTimePicker()
        }

        buttonTest.setOnClickListener {
            testNotification()
        }
    }

    private fun showTimePicker() {
        val hour = prefs.getInt(KEY_HOUR, DEFAULT_HOUR)
        val minute = prefs.getInt(KEY_MINUTE, DEFAULT_MINUTE)

        TimePickerDialog(this, { _, selectedHour, selectedMinute ->
            prefs.edit()
                .putInt(KEY_HOUR, selectedHour)
                .putInt(KEY_MINUTE, selectedMinute)
                .apply()

            updateTimeText(selectedHour, selectedMinute)

            if (switchNotifications.isChecked) {
                scheduleNotifications()
            }
        }, hour, minute, true).show()
    }

    private fun updateTimeText(hour: Int, minute: Int) {
        timeText.text = getString(R.string.time_set, hour, minute)
    }

    private fun scheduleNotifications() {
        val hour = prefs.getInt(KEY_HOUR, DEFAULT_HOUR)
        val minute = prefs.getInt(KEY_MINUTE, DEFAULT_MINUTE)

        val currentTime = Calendar.getInstance()
        val scheduledTime = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)

            if (before(currentTime)) {
                add(Calendar.DAY_OF_MONTH, 1)
            }
        }

        val delay = scheduledTime.timeInMillis - currentTime.timeInMillis

        val workRequest = PeriodicWorkRequestBuilder<DailyNotificationWorker>(
            1, TimeUnit.DAYS
        )
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .addTag("daily_motivation")
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "daily_motivation",
            ExistingPeriodicWorkPolicy.REPLACE,
            workRequest
        )
    }

    private fun cancelNotifications() {
        WorkManager.getInstance(this).cancelAllWorkByTag("daily_motivation")
    }

    private fun testNotification() {
        val workRequest = OneTimeWorkRequestBuilder<DailyNotificationWorker>()
            .build()

        WorkManager.getInstance(this).enqueue(workRequest)
        Toast.makeText(this, "Notifica di test inviata!", Toast.LENGTH_SHORT).show()
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    PERMISSION_REQUEST_CODE
                )
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Permesso notifiche concesso!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    this,
                    "Permesso notifiche negato. L'app potrebbe non funzionare correttamente.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}
