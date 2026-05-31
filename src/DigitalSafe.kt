class DigitalSafe {
    private var accumulatedFund = 0.0
    private val lock = Any()

    fun processGuess(name: String, guess: Int, generatedNumber: Int): Response =
        synchronized(lock) {
            accumulatedFund += 2.0

            return if (guess == generatedNumber) {
                val reward = accumulatedFund * 0.6
                accumulatedFund = 0.0
                Response("Cofre aberto, $name! Ganhou R$ $reward")
            } else
                Response("Código errado, $name. O cofre tem R$ $accumulatedFund acumulados.")

        }
}