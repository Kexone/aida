import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class QuestionRequest(val question: String)

@Serializable
data class AnswerResponse(val answer: String)

val httpClient = HttpClient(CIO) {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}

@Composable
@Preview
fun App() {
    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("Zde se zobrazí odpověď...") }
    var isLoading by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            TextField(
                value = question,
                onValueChange = { question = it },
                label = { Text("Zadejte otázku") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    scope.launch {
                        isLoading = true
                        answer = try {
                            withContext(Dispatchers.IO) {
                                val response = httpClient.post("http://localhost:8000/ask") {
                                    contentType(ContentType.Application.Json)
                                    setBody(QuestionRequest(question))
                                }
                                if (response.status.isSuccess()) {
                                    response.body<AnswerResponse>().answer
                                } else {
                                    "Chyba serveru (${response.status.value}): ${response.bodyAsText()}"
                                }
                            }
                        } catch (e: Exception) {
                            "Chyba připojení: ${e.message}"
                        }
                        isLoading = false
                        question = ""
                    }
                },
                enabled = question.isNotBlank() && !isLoading,
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(if (isLoading) "Odesílám..." else "Odeslat")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = answer,
                fontSize = 16.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colors.surface)
                    .padding(12.dp)
            )
        }
    }
}

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Aida") {
        App()
    }
}
