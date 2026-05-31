import java.io.Serializable

data class Request(
    val name: String,
    val guess: Int
) : Serializable
