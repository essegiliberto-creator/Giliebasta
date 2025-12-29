package com.giliebasta.motivational

object MotivationalMessages {
    private val messages = listOf(
        "Oggi è il giorno perfetto per iniziare qualcosa di nuovo! 🌟",
        "Credi in te stesso e tutto diventa possibile! 💪",
        "Ogni grande viaggio inizia con un piccolo passo. Fai il tuo oggi! 🚀",
        "Le sfide sono opportunità travestite. Affrontale con coraggio! ⚡",
        "Non importa quanto sia lento il tuo progresso, stai comunque superando chi non ci prova! 🏃",
        "Il successo è la somma di piccoli sforzi ripetuti giorno dopo giorno. 📈",
        "Oggi scegli di essere più forte delle tue scuse! 💎",
        "La differenza tra ordinario e straordinario è quel piccolo 'extra'. Dallo oggi! ✨",
        "Non aspettare il momento perfetto. Prendi il momento e rendilo perfetto! ⏰",
        "Il tuo unico limite sei tu stesso. Rompi le barriere oggi! 🔥",
        "Sorridi, oggi hai l'opportunità di fare la differenza! 😊",
        "La persistenza batte il talento ogni singolo giorno. Continua ad andare avanti! 🎯",
        "Ogni mattina è una nuova possibilità per essere la versione migliore di te stesso! 🌅",
        "Non guardare l'orologio, fai quello che fa lui: continua ad andare avanti! ⏱️",
        "Il segreto per andare avanti è iniziare. Inizia oggi! 🚪",
        "Sei più coraggioso di quanto credi e più forte di quanto sembri! 🦁",
        "Trasforma i tuoi sogni in piani e i tuoi piani in realtà! 🎨",
        "Oggi è un'ottima giornata per avere un'ottima giornata! ☀️",
        "Non smettere mai di credere in te stesso. Sei capace di cose incredibili! 🌈",
        "La motivazione ti fa iniziare, l'abitudine ti fa continuare. Crea la tua oggi! 🔄",
        "Ogni esperto è stato una volta un principiante. Continua a imparare! 📚",
        "Il fallimento è solo l'opportunità di ricominciare in modo più intelligente! 🧠",
        "Fai oggi quello che gli altri non vogliono fare, domani farai ciò che gli altri non possono fare! 🏆",
        "L'unico modo per fare un ottimo lavoro è amare quello che fai! ❤️",
        "Non contare i giorni, fai che i giorni contino! 📅",
        "Sei nato per essere straordinario. Oggi è il giorno per dimostrarlo! 🌟",
        "Le opportunità non accadono, le crei. Inizia oggi! 🛠️",
        "Il duro lavoro batte il talento quando il talento non lavora duro! 💼",
        "Sii la ragione per cui qualcuno sorride oggi! 🌻",
        "Il momento migliore per piantare un albero era 20 anni fa. Il secondo momento migliore è ora! 🌳"
    )

    fun getRandomMessage(): String {
        return messages.random()
    }

    fun getMessageByIndex(index: Int): String {
        return messages[index % messages.size]
    }

    fun getTotalMessages(): Int = messages.size
}
