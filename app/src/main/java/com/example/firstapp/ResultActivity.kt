import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class ResultActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 5)
        setContent {
            MaterialTheme {
                ResultScreen(
                    score = score,
                    total = total,
                    onAction = {
                        startActivity(
                            Intent(this, MainActivity::class.java)
                                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                        )
                        finish()
                    }
                )
            }
        }
    }
}

@Composable
fun ResultScreen(score: Int, total: Int, onAction: () -> Unit) {
    val percent = if (total > 0) (score * 100) / total else 0
    val grade = when {
        percent >= 90 -> "5 (Отлично)"
        percent >= 75 -> "4 (Хорошо)"
        percent >= 60 -> "3 (Удовл.)"
        else -> "2 (Неуд.)"
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Тест завершён!", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(24.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Правильно: $score / $total", fontSize = 20.sp)
                Spacer(Modifier.height(8.dp))
                Text("$percent%", fontSize = 36.sp, color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(8.dp))
                Text("Оценка: $grade", fontSize = 20.sp)
            }
        }
        Spacer(Modifier.height(32.dp))
        Button(
            onClick = onAction,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("На главную")
        }
    }
}