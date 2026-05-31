import java.io.ObjectInputStream
import java.io.ObjectOutputStream
import java.net.ServerSocket
import kotlin.concurrent.thread
import kotlin.random.Random

private const val port = 5000

fun main() {
    val serverSocket = ServerSocket(port)
    val safe = DigitalSafe()

    println("Servidor do cofre digital rodando e escutando na porta $port")

    while (true) {
        val clientSocket = serverSocket.accept()
        println("Novo cliente conectado: ${clientSocket.inetAddress.hostAddress}")

        thread {
            try {
                val output = ObjectOutputStream(clientSocket.getOutputStream())
                output.flush()
                val input = ObjectInputStream(clientSocket.getInputStream())

                val request = input.readObject() as Request
                val name = request.name
                val guess = request.guess

                println("Cliente: $name apostou no número $guess")

                val randomNumber = Random.nextInt(0, 1000)
                println("Número gerado para $name: $randomNumber")

                val response = safe.processGuess(name, guess, randomNumber)
                output.writeObject(response)
                output.flush()
            } catch (e: Exception) {
                println("Erro na comunicação com o cliente: ${e.message}")
            } finally {
                clientSocket.close()
            }
        }
    }
}