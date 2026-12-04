package udg.cuvalles.viewmodeldemo

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GameViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(GameUiState())

    val uiState: StateFlow<GameUiState> =
        _uiState.asStateFlow()

    var userGuess by mutableStateOf("")
        private set

    private lateinit var currentWord: String

    private val usedWords = mutableSetOf<String>()

    init {
        resetGame()
    }

    private fun shuffleCurrentWord(word: String): String {

        var scrambledWord = word.toList()
            .shuffled()
            .joinToString("")

        while (scrambledWord == word) {

            scrambledWord = word.toList()
                .shuffled()
                .joinToString("")

        }

        return scrambledWord
    }

    private fun pickRandomWordAndShuffle(): String {

        currentWord = allWords
            .filter { it !in usedWords }
            .random()

        usedWords.add(currentWord)

        return shuffleCurrentWord(currentWord)
    }

    fun resetGame() {

        usedWords.clear()

        userGuess = ""

        _uiState.value = GameUiState(
            currentScrambledWord =
                pickRandomWordAndShuffle()
        )
    }

    fun updateUserGuess(guessedWord: String) {

        userGuess = guessedWord

    }

    fun checkUserGuess() {

        if (_uiState.value.isGameOver) return

        if (
            userGuess.trim().equals(
                currentWord,
                ignoreCase = true
            )
        ) {

            val updatedScore =
                _uiState.value.score + SCORE_INCREASE

            updateGameState(updatedScore)

        } else {

            _uiState.update { currentState ->

                currentState.copy(
                    isGuessedWordWrong = true
                )

            }
        }

        updateUserGuess("")
    }

    fun skipWord() {

        if (_uiState.value.isGameOver) return

        updateGameState(_uiState.value.score)

        updateUserGuess("")
    }

    private fun updateGameState(updatedScore: Int) {

        if (usedWords.size == MAX_NO_OF_WORDS) {

            _uiState.update { currentState ->

                currentState.copy(
                    isGuessedWordWrong = false,
                    score = updatedScore,
                    isGameOver = true
                )

            }

        } else {

            val nextWord = pickRandomWordAndShuffle()

            _uiState.update { currentState ->

                currentState.copy(
                    isGuessedWordWrong = false,
                    currentScrambledWord = nextWord,
                    currentWordCount =
                        currentState.currentWordCount + 1,
                    score = updatedScore
                )

            }
        }
    }
}