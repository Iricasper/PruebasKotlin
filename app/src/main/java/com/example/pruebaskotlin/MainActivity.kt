package com.example.pruebaskotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.pruebaskotlin.ui.theme.PruebasKotlinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PruebasKotlinTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    GreetingText(
                        message = "Esto es una prueba",
                        modifier = Modifier.padding(innerPadding).background(color = Color.Magenta)
                    )
                }
            }
        }
    }
}

@Composable
fun GreetingText(message: String, modifier: Modifier = Modifier) {
    Text(text = message, modifier = modifier, color=Color.White)
}

/*@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}*/


@Preview(showBackground = true)
@Composable
fun GreetingTextPreview() {
    PruebasKotlinTheme {
        GreetingText("Esto es una prueba")
    }
}
