package com.example.ej03_navegacion.navegacion

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun InputView(navController: NavHostController) {

    var anio by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text("Ingresa tu año de nacimiento")

        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = anio,
            onValueChange = { anio = it },
            label = { Text("Año") }
        )

        Spacer(modifier = Modifier.height(20.dp))

        FloatingActionButton(
            onClick = {
                val anioInt = anio.toIntOrNull() ?: 0
                val edad = 2026 - anioInt
                navController.navigate("result/$edad")
            }
        ) {
            Text("→")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InputPreview() {
    InputView(navController = rememberNavController())
}