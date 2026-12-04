package udg.cuvalles.viewmodeldemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF3674B5),
                    background = Color(0xFFEFF3F8),
                    surface = Color(0xFFFFFFFF),
                    onSurface = Color(0xFF1E3A5F)
                )
            ) {

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color(0xFFEFF3F8)
                ) { innerPadding ->

                    GameScreen(
                        modifier = Modifier.padding(
                            innerPadding
                        )
                    )

                }
            }
        }
    }
}