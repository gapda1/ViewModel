package udg.cuvalles.viewmodeldemo

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

private val AzulOscuro = Color(0xFF1E3A5F)
private val AzulPrincipal = Color(0xFF3674B5)
private val AzulClaro = Color(0xFFDCEBFA)
private val GrisTexto = Color(0xFF64748B)
private val Blanco = Color(0xFFFFFFFF)

@Composable
fun GameScreen(
    modifier: Modifier = Modifier,
    gameViewModel: GameViewModel = viewModel()
) {

    val gameUiState by
    gameViewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = AzulOscuro
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Adivina la palabra",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Blanco
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Unscramble - ViewModel",
                    fontSize = 14.sp,
                    color = AzulClaro
                )
            }
        }

        GameLayout(
            currentScrambledWord =
                gameUiState.currentScrambledWord,
            wordCount =
                gameUiState.currentWordCount,
            userGuess =
                gameViewModel.userGuess,
            isGuessWrong =
                gameUiState.isGuessedWordWrong,
            onUserGuessChanged =
                gameViewModel::updateUserGuess,
            onKeyboardDone =
                gameViewModel::checkUserGuess
        )

        Button(
            onClick = gameViewModel::checkUserGuess,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AzulPrincipal
            )
        ) {

            Text(
                text = "Comprobar",
                fontSize = 16.sp
            )
        }

        OutlinedButton(
            onClick = gameViewModel::skipWord,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) {

            Text(
                text = "Saltar palabra",
                fontSize = 16.sp,
                color = AzulPrincipal
            )
        }

        GameStatus(
            score = gameUiState.score
        )

        if (gameUiState.isGameOver) {

            FinalScoreDialog(
                score = gameUiState.score,
                onPlayAgain = gameViewModel::resetGame
            )

        }
    }
}

@Composable
fun GameLayout(
    currentScrambledWord: String,
    wordCount: Int,
    userGuess: String,
    isGuessWrong: Boolean,
    onUserGuessChanged: (String) -> Unit,
    onKeyboardDone: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Blanco
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            Surface(
                modifier = Modifier.align(Alignment.End),
                shape = RoundedCornerShape(8.dp),
                color = AzulClaro
            ) {

                Text(
                    text = "Palabra $wordCount de $MAX_NO_OF_WORDS",
                    color = AzulOscuro,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(10.dp)
                )
            }

            Text(
                text = currentScrambledWord,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = AzulOscuro,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Ordena las letras para encontrar la palabra correcta.",
                fontSize = 15.sp,
                color = GrisTexto,
                textAlign = TextAlign.Center
            )

            OutlinedTextField(
                value = userGuess,
                onValueChange = onUserGuessChanged,
                singleLine = true,
                isError = isGuessWrong,
                label = {

                    Text(
                        if (isGuessWrong)
                            "Respuesta incorrecta"
                        else
                            "Escribe tu respuesta"
                    )

                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { onKeyboardDone() }
                )
            )
        }
    }
}

@Composable
fun GameStatus(score: Int) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Blanco
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Puntuación actual",
                fontSize = 15.sp,
                color = GrisTexto
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "$score puntos",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = AzulOscuro
            )
        }
    }
}

@Composable
fun FinalScoreDialog(
    score: Int,
    onPlayAgain: () -> Unit
) {

    val activity = LocalContext.current as? Activity

    AlertDialog(
        onDismissRequest = {},
        title = {

            Text("¡Partida terminada!")

        },
        text = {

            Text("Tu puntuación final es de $score puntos.")

        },
        confirmButton = {

            TextButton(onClick = onPlayAgain) {

                Text("Volver a jugar")

            }
        },
        dismissButton = {

            TextButton(
                onClick = { activity?.finish() }
            ) {

                Text("Salir")

            }
        }
    )
}