# 💪 App Messaggi Motivazionali

Un'applicazione Android che invia messaggi motivazionali ogni mattina per iniziare la giornata con energia e positività!

## 📱 Caratteristiche

- ✅ **Notifiche giornaliere programmabili**: Scegli l'orario perfetto per ricevere il tuo messaggio motivazionale
- ✅ **30+ messaggi motivazionali**: Una ricca collezione di frasi ispiratrici in italiano
- ✅ **Interfaccia semplice e intuitiva**: Controlli facili per configurare le notifiche
- ✅ **Persistenza dopo riavvio**: Le notifiche continuano anche dopo il riavvio del dispositivo
- ✅ **Test istantaneo**: Prova subito una notifica per vedere come funziona
- ✅ **Completamente offline**: Nessuna connessione internet necessaria

## 🚀 Come Utilizzare l'App

### 1. Installazione

#### Requisiti
- Android Studio Arctic Fox (2020.3.1) o superiore
- Android SDK 24 o superiore (Android 7.0+)
- JDK 17

#### Passi per l'installazione

1. **Clona il repository**
   ```bash
   git clone https://github.com/essegiliberto-creator/Giliebasta.git
   cd Giliebasta
   ```

2. **Apri il progetto in Android Studio**
   - Avvia Android Studio
   - Seleziona "Open an Existing Project"
   - Naviga alla cartella del progetto e aprila

3. **Sincronizza il progetto**
   - Android Studio sincronizzerà automaticamente le dipendenze Gradle
   - Attendi il completamento della sincronizzazione

4. **Collega un dispositivo Android o avvia un emulatore**
   - Per un dispositivo fisico: abilita le "Opzioni sviluppatore" e il "Debug USB"
   - Per un emulatore: crea un AVD (Android Virtual Device) dal AVD Manager

5. **Compila ed esegui**
   - Clicca sul pulsante "Run" (▶️) in Android Studio
   - L'app verrà compilata e installata sul dispositivo/emulatore

### 2. Configurazione

1. **Al primo avvio**
   - L'app richiederà il permesso per inviare notifiche (Android 13+)
   - Concedi il permesso per permettere all'app di funzionare correttamente

2. **Abilita le notifiche**
   - Attiva lo switch "Abilita Notifiche Mattutine"
   - Le notifiche saranno automaticamente programmate

3. **Imposta l'orario**
   - Clicca su "Imposta Orario"
   - Seleziona l'ora desiderata per ricevere il messaggio motivazionale
   - L'orario predefinito è 8:00

4. **Testa la notifica**
   - Clicca su "Testa Notifica" per ricevere immediatamente un messaggio
   - Verifica che le notifiche funzionino correttamente

## 🏗️ Struttura del Progetto

```
Giliebasta/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/giliebasta/motivational/
│   │       │   ├── MainActivity.kt              # Activity principale
│   │       │   ├── DailyNotificationWorker.kt  # Worker per notifiche
│   │       │   ├── NotificationHelper.kt       # Helper per gestire notifiche
│   │       │   ├── MotivationalMessages.kt     # Database messaggi
│   │       │   └── BootReceiver.kt             # Receiver per riavvio
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   └── activity_main.xml       # Layout UI principale
│   │       │   └── values/
│   │       │       ├── strings.xml             # Stringhe dell'app
│   │       │       ├── colors.xml              # Colori
│   │       │       └── themes.xml              # Temi
│   │       └── AndroidManifest.xml             # Manifest dell'app
│   └── build.gradle                            # Configurazione Gradle app
├── build.gradle                                # Configurazione Gradle root
├── settings.gradle                             # Impostazioni Gradle
└── README.md                                   # Questo file
```

## 🔧 Componenti Tecnici

### MainActivity
- Gestisce l'interfaccia utente
- Salva le preferenze dell'utente
- Programma le notifiche giornaliere usando WorkManager
- Richiede i permessi necessari

### DailyNotificationWorker
- Worker di WorkManager che esegue il lavoro in background
- Seleziona un messaggio casuale
- Invia la notifica all'orario programmato

### NotificationHelper
- Crea il canale di notifica (Android 8.0+)
- Gestisce la visualizzazione delle notifiche
- Configura suoni, vibrazioni e LED

### MotivationalMessages
- Contiene 30+ messaggi motivazionali in italiano
- Fornisce metodi per ottenere messaggi casuali
- Facilmente espandibile con nuovi messaggi

### BootReceiver
- Riceve l'evento BOOT_COMPLETED
- Riprogramma le notifiche dopo il riavvio del dispositivo
- Mantiene la persistenza della configurazione

## 📝 Permessi Richiesti

L'app richiede i seguenti permessi:

- `POST_NOTIFICATIONS`: Per inviare notifiche (Android 13+)
- `SCHEDULE_EXACT_ALARM`: Per programmare notifiche precise
- `RECEIVE_BOOT_COMPLETED`: Per ripristinare le notifiche dopo il riavvio
- `WAKE_LOCK`: Per svegliare il dispositivo quando necessario

## 🎨 Personalizzazione

### Aggiungere nuovi messaggi

Modifica il file `MotivationalMessages.kt` e aggiungi nuovi messaggi alla lista:

```kotlin
private val messages = listOf(
    "Il tuo nuovo messaggio motivazionale! 🎯",
    // ... altri messaggi
)
```

### Modificare l'orario predefinito

Nel file `MainActivity.kt`, modifica le costanti:

```kotlin
private const val DEFAULT_HOUR = 8    // Ora predefinita
private const val DEFAULT_MINUTE = 0  // Minuto predefinito
```

### Cambiare il tema e i colori

Modifica i file in `app/src/main/res/values/`:
- `colors.xml`: Per cambiare i colori
- `themes.xml`: Per modificare il tema dell'app

## 🔄 Come Funziona

1. L'utente abilita le notifiche e imposta l'orario desiderato
2. L'app programma un lavoro periodico usando WorkManager
3. Ogni giorno all'orario specificato, il DailyNotificationWorker:
   - Seleziona un messaggio casuale dalla collezione
   - Crea e invia una notifica
4. Se il dispositivo viene riavviato, il BootReceiver:
   - Rileva il riavvio
   - Riprogramma automaticamente le notifiche

## 📱 Requisiti di Sistema

- **Versione Android minima**: Android 7.0 (API 24)
- **Versione Android target**: Android 14 (API 34)
- **Permessi**: Notifiche, Allarmi, Boot

## 🛠️ Tecnologie Utilizzate

- **Linguaggio**: Kotlin
- **UI**: Material Design Components
- **Scheduling**: WorkManager (AndroidX)
- **Persistenza**: SharedPreferences
- **Build System**: Gradle

## 🐛 Risoluzione Problemi

### Le notifiche non vengono ricevute

1. Verifica che i permessi siano stati concessi
2. Controlla le impostazioni di notifica del sistema
3. Assicurati che l'app non sia in modalità risparmio batteria
4. Su alcuni dispositivi (es. Xiaomi, Huawei), aggiungi l'app alle eccezioni di risparmio energetico

### Le notifiche si fermano dopo il riavvio

1. Verifica che il permesso RECEIVE_BOOT_COMPLETED sia concesso
2. Su alcuni dispositivi, abilita l'avvio automatico per l'app nelle impostazioni

### L'app si chiude inaspettatamente

1. Controlla i log in Android Studio (Logcat)
2. Verifica che tutte le dipendenze siano sincronizzate correttamente
3. Prova a pulire e ricompilare il progetto (Build > Clean Project, poi Build > Rebuild Project)

## 📄 Licenza

Questo progetto è rilasciato sotto licenza MIT. Sentiti libero di usarlo, modificarlo e distribuirlo!

## 👨‍💻 Contributi

I contributi sono benvenuti! Se hai idee per migliorare l'app:

1. Fai un fork del progetto
2. Crea un branch per la tua feature (`git checkout -b feature/NuovaFeature`)
3. Commit delle modifiche (`git commit -m 'Aggiungi nuova feature'`)
4. Push al branch (`git push origin feature/NuovaFeature`)
5. Apri una Pull Request

## 📧 Contatti

Per domande, suggerimenti o problemi, apri una issue su GitHub!

---

**Inizia ogni giorno con la giusta motivazione! 🌟**
