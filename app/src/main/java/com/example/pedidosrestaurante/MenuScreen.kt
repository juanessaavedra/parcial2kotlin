package com.example.pedidosrestaurante

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    carrito: MutableList<Pair<Producto, Int>>,
    onNavigateToResumen: () -> Unit
) {
    val totalItems = carrito.sumOf { it.second }
    // Categorías extraídas dinámicamente, nunca hardcodeadas
    val categorias = productosMenu.map { it.categoria }.distinct()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("PedidosRestaurante") },
                actions = {
                    IconButton(onClick = onNavigateToResumen) {
                        Box {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = "Carrito"
                            )
                            if (totalItems > 0) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .size(16.dp)
                                        .background(Color.Red, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = totalItems.toString(),
                                        color = Color.White,
                                        fontSize = 10.sp,
                                        lineHeight = 10.sp
                                    )
                                }
                            }
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            categorias.forEach { categoria ->
                item {
                    Text(
                        text = categoria,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.primaryContainer)
                            .padding(horizontal = 16.dp, vertical = 10.dp)
                    )
                }
                val productosFiltrados = productosMenu.filter { it.categoria == categoria }
                items(productosFiltrados) { producto ->
                    ProductoItem(
                        producto = producto,
                        onAgregar = {
                            val idx = carrito.indexOfFirst { it.first == producto }
                            if (idx >= 0) {
                                val (prod, qty) = carrito[idx]
                                carrito[idx] = prod to (qty + 1)
                            } else {
                                carrito.add(producto to 1)
                            }
                        }
                    )
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                }
            }
        }
    }
}

@Composable
fun ProductoItem(producto: Producto, onAgregar: () -> Unit) {
    val clickableModifier = if (producto.disponible) {
        Modifier.clickable { onAgregar() }
    } else {
        Modifier
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(clickableModifier)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        val textColor = if (producto.disponible)
            MaterialTheme.colorScheme.onSurface
        else
            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
        val decoration = if (producto.disponible) TextDecoration.None else TextDecoration.LineThrough

        Text(
            text = producto.nombre,
            style = MaterialTheme.typography.bodyLarge,
            textDecoration = decoration,
            color = textColor,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = "$${"%.2f".format(producto.precio)}",
            style = MaterialTheme.typography.bodyLarge,
            textDecoration = decoration,
            color = if (producto.disponible) MaterialTheme.colorScheme.primary else textColor
        )
    }
}
