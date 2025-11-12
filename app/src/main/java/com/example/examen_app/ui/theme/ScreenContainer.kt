package com.example.examen_app.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examen_app.ui.theme.Pages.LoginPage
import com.example.examen_app.ui.theme.Pages.RegisterPage

@Composable
@Preview
fun ScreenContainer() {
    // 1. Crear y recordar el NavController
    val navHostController = rememberNavController()

    // 2. Definir el NavHost
    NavHost(
        navController = navHostController,
        startDestination = NavGraph.Login.route // La pantalla de bienvenida es el inicio
    ) {
        // --- DESTINO: LOGIN ---
        composable(NavGraph.Login.route) {
            LoginPage(
                onOpenRegisterClicked = {
                    // Navega a la pantalla de Registro
                    navHostController.navigate(NavGraph.Register.route)
                }
            )
        }

        // --- DESTINO: REGISTER ---
        composable(NavGraph.Register.route) {
            RegisterPage(
                onOpenLoginClicked = {
                    // Navega a la pantalla de Login (para volver)
                    navHostController.navigate(NavGraph.Login.route)
                }
            )
        }


    }
}
