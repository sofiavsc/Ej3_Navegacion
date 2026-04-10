package com.example.ej03_navegacion.navegacion

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*

@Composable
fun NavManager(modifier: Modifier = Modifier) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "input",
        modifier = modifier
    ) {

        composable("input") {
            InputView(navController)
        }

        composable("result/{edad}") { backStackEntry ->

            val edad = backStackEntry.arguments
                ?.getString("edad")
                ?.toIntOrNull() ?: 0

            ResultView(edad)
        }
    }
}