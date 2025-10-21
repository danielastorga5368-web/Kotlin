package com.example.multiplicaciones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.multiplicaciones.ui.theme.MultiplicacionesTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MultiplicacionesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val viewModel: ViewModel = viewModel()
   Column {
       TextField(
           value = viewModel.inputText,
           onValueChange = { viewModel.onInputChange(it) },
           label = { Text("Dime un número") }
       )

       Spacer(modifier = Modifier.height(16.dp))

       Button(onClick = { viewModel.generateTable() }) {
           Text("Mostrar tabla de multiplicar")
       }

       viewModel.resultList.forEach { line ->
           Text(text = line)
       }

       Spacer(modifier = Modifier.height(32.dp))

       TextField(
           value = viewModel.kmInput,
           onValueChange = { viewModel.onKmInputChange(it) },
           label = { Text("Introduce kilómetros") }
       )

       Spacer(modifier = Modifier.height(16.dp))

       Button(onClick = { viewModel.convertKmToMeters() }) {
           Text("Convertir a metros")
       }

       Spacer(modifier = Modifier.height(8.dp))

       if (viewModel.metersResult.isNotEmpty()) {
           Text(text = "Resultado: ${viewModel.metersResult}")
       }
   }
}

