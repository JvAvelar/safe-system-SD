import java.io.ObjectInputStream
import java.io.ObjectOutputStream
import java.net.Socket

fun main() {
    println("=== Bem-vindo ao Jogo do Cofre Digital ===")
    println("==============================================")

    print("Digite seu nome: ")
    val name = readln().trim()

    if (name.isEmpty() || name.length <= 2) {
        print("Nome não pode ser vazio ou curto demais. Execute novamente e informe um nome!")
        return
    }

    print("Digite sua aposta (0 a 999): ")
    val guess = readln().toIntOrNull()

    if (guess == null || guess !in 0..999) {
        println("Aposta inválida. O valor tem que ser um número de 0 a 999. Tente novamente!")
        return
    }

    try {
        val socket = Socket("127.0.0.1", 5000)

        val output = ObjectOutputStream(socket.getOutputStream())
        output.flush()
        val input = ObjectInputStream(socket.getInputStream())

        val request = Request(name, guess)
        output.writeObject(request)
        output.flush()

        val response = input.readObject() as Response

        println("\n--- MENSAGEM DO SERVIDOR ---")
        println(response.message)
        println("----------------------------\n")

        socket.close()

    } catch (e: Exception) {
        println("Erro ao conectar com o servidor: ${e.message}")
        println("Verifique se o Servidor está rodando antes de iniciar o Cliente.")
    }
}