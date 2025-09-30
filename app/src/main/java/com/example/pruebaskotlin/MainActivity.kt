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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontStyle.Companion
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.pruebaskotlin.ui.theme.PruebasKotlinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PruebasKotlinTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    GreetingText(
                        message = "Esto es una prueba de una aplicacion que esta corriendo en clase",
                        firma = "Iris Castro",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun GreetingText(message: String, firma: String, modifier: Modifier = Modifier) {
    Text(
        text = message,
        modifier = modifier.background(color = Color.Magenta).padding(8.dp),
        color=Color.White,
        fontSize = 30.sp,
        textAlign = TextAlign.Center
    )
    Text(
        text = firma,
        modifier = modifier.padding(6.dp),
        color = Color(0xFFFABADA),
        // fontSize = ,
        fontStyle = FontStyle.Italic,
        textAlign = TextAlign.End
    )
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
        GreetingText("Esto es una prueba", "Yo")
    }
}
