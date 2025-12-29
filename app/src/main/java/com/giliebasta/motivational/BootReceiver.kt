package com.giliebasta.motivational

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.work.*
import java.util.*
import java.util.concurrent.TimeUnit

class BootReceiver : BroadcastReceiver() {

    companion object {
        private const val PREFS_NAME = "MotivationalPrefs"
        private const val KEY_ENABLED = "notifications_enabled"
        private const val KEY_HOUR = "notification_hour"
        private const val KEY_MINUTE = "notification_minute"
        private const val DEFAULT_HOUR = 8
        private const val DEFAULT_MINUTE = 0
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val enabled = prefs.getBoolean(KEY_ENABLED, false)

            if (enabled) {
                scheduleNotifications(context, prefs)
            }
        }
    }

    private fun scheduleNotifications(context: Context, prefs: android.content.SharedPreferences) {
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

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "daily_motivation",
            ExistingPeriodicWorkPolicy.REPLACE,
            workRequest
        )
    }
}
