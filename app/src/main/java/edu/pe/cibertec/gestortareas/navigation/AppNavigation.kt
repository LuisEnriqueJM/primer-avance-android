package edu.pe.cibertec.gestortareas.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import edu.pe.cibertec.gestortareas.ui.screens.*

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Welcome.route
    ) {
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Menu.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Menu.route) {
            MenuScreen(
                onNavigateToProductos = {
                    navController.navigate(Screen.Productos.route)
                },
                onNavigateToLibroMundo = {
                    navController.navigate(Screen.LibroMundo.route)
                },
                onNavigateToTareas = {
                    navController.navigate(Screen.Tareas.route)
                },
                onLogout = {
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(Screen.Menu.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Productos.route) {
            ProductosScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.LibroMundo.route) {
            PantallaLibroMundo()
        }

        composable(Screen.Tareas.route) {
            PantallaPrincipal()
        }
    }
}
