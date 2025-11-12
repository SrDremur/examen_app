package com.example.examen_app.ui.theme

sealed class NavGraph (val route: String) {
    data object Welcome: NavGraph (route = "welcome_screen")
    data object Login: NavGraph (route = "login_screen")
    data object Register: NavGraph (route = "register_screen")
    data object Main: NavGraph (route = "main_screen")

    data object Settings: NavGraph (route = "Settings_screen")

    data object Edit: NavGraph(route = "Edit_Screen")

}