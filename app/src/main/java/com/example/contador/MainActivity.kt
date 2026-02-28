package com.example.contador

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.contador.ui.theme.ContadorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ContadorTheme {
                ContadorApp()
            }
        }
    }
}

@Composable
fun ContadorApp() {
    var contador by remember { mutableStateOf(0) }

    val colorTexto = when {
        contador >= 10 -> Color.Red
        contador >= 5 -> Color.Blue
        else -> Color.Black
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Has presionado el botón $contador veces",
            color = colorTexto,
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { contador++ }) {
            Text("Incrementar")
        }

        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { contador = 0 }) {
            Text("Reiniciar")
        }

        if (contador >= 10) {
            Spacer(modifier = Modifier.height(16.dp))
            Text("¡Meta alcanzada!")
        }
    }
}
