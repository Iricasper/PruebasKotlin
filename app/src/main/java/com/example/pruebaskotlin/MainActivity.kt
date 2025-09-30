package com.example.pruebaskotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pruebaskotlin.ui.theme.PruebasKotlinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PruebasKotlinTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GreetingImage(
                        message = "Esto es una prueba de app móvil",
                        firma = "Iris Castro",
                        modifier = Modifier
                            .padding(innerPadding)
                            .background(color = Color.Black)
                    )
                }
            }
        }
    }
}

@Composable
fun GreetingText(message: String, firma: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center, modifier = modifier
    ) {
        Text(
            text = message,
            color = Color.White,
            fontSize = 32.sp,
            lineHeight = 36.sp,
            textAlign = TextAlign.Center
        )
        Text(
            text = firma,
            color = Color(0xFFFABADA),
            fontSize = 24.sp,
            fontStyle = FontStyle.Italic,
            modifier = Modifier
                .padding(16.dp)
                .align(alignment = Alignment.End)
        )
    }
}

@Composable
fun GreetingImage(message: String, firma: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center, modifier = modifier
    ) {
    val image = painterResource(R.drawable.croc)
    Image(
        painter = image,
        contentDescription = "Un cocodrilo muy chulo"
    )
        Text(
            text = message,
            color = Color.White,
            fontSize = 32.sp,
            lineHeight = 36.sp,
            textAlign = TextAlign.Center
        )
        Text(
            text = firma,
            color = Color(0xFFFABADA),
            fontSize = 24.sp,
            fontStyle = FontStyle.Italic,
            modifier = Modifier
                .padding(16.dp)
                .align(alignment = Alignment.End)
        )
    }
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
