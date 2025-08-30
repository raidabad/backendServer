import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.request.*
import io.ktor.server.routing.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.Serializable
import java.io.ByteArrayOutputStream
import java.io.PrintStream
import javax.script.ScriptEngineManager

fun main() {
    embeddedServer(Netty, port = 9090) {
        install(ContentNegotiation) { json() }

        routing {
            post("/run") {
                val request = call.receive<RunRequest>()
                val engine = ScriptEngineManager().getEngineByExtension("kts")
                    ?: throw Exception("Kotlin scripting engine not found")

                val originalOut = System.out
                val originalErr = System.err
                val outBuffer = ByteArrayOutputStream()
                val errBuffer = ByteArrayOutputStream()

                System.setOut(PrintStream(outBuffer))
                System.setErr(PrintStream(errBuffer))

                try {
                    val result = engine.eval(request.code)
                    call.respond(RunResponse(
                        success = true,
                        result = result?.toString(),
                        stdout = outBuffer.toString(),
                        stderr = errBuffer.toString(),
                        errorMessage = null
                    ))
                } catch (t: Throwable) {
                    call.respond(RunResponse(
                        success = false,
                        result = null,
                        stdout = outBuffer.toString(),
                        stderr = errBuffer.toString(),
                        errorMessage = t.message
                    ))
                } finally {
                    System.setOut(originalOut)
                    System.setErr(originalErr)
                }
            }
        }
    }.start(wait = true)
}

@Serializable
data class RunRequest(val code: String)

@Serializable
data class RunResponse(
    val success: Boolean,
    val result: String?,
    val stdout: String,
    val stderr: String,
    val errorMessage: String?
)
