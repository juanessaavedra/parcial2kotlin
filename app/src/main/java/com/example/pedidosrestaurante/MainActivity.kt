package com.example.pedidosrestaurante

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pedidosrestaurante.ui.theme.PedidosrestauranteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PedidosrestauranteTheme {
                val navController = rememberNavController()
                val carrito = remember { mutableStateListOf<Pair<Producto, Int>>() }
                var observaciones by remember { mutableStateOf("") }

                NavHost(navController = navController, startDestination = "menu") {
                    composable("menu") {
                        MenuScreen(
                            carrito = carrito,
                            onNavigateToResumen = { navController.navigate("resumen") }
                        )
                    }
                    composable("resumen") {
                        ResumenScreen(
                            carrito = carrito,
                            observaciones = observaciones,
                            onObservacionesChange = { observaciones = it },
                            onConfirmar = { numeroPedido ->
                                navController.navigate("confirmacion/$numeroPedido")
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("confirmacion/{numeroPedido}") { backStackEntry ->
                        val numeroPedido =
                            backStackEntry.arguments?.getString("numeroPedido")?.toIntOrNull() ?: 0
                        ConfirmacionScreen(
                            numeroPedido = numeroPedido,
                            carrito = carrito.toList(),
                            observaciones = observaciones,
                            onNuevoPedido = {
                                carrito.clear()
                                observaciones = ""
                                navController.popBackStack("menu", false)
                            }
                        )
                    }
                }
            }
        }
    }
}
