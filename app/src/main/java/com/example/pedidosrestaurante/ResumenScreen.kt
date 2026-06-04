package com.example.pedidosrestaurante

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResumenScreen(
    carrito: MutableList<Pair<Producto, Int>>,
    observaciones: String,
    onObservacionesChange: (String) -> Unit,
    onConfirmar: (Int) -> Unit,
    onBack: () -> Unit
) {
    val total = carrito.sumOf { (producto, cantidad) -> producto.precio * cantidad }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Resumen del Pedido") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyColumn(modifier = Modifier.weight(1f)) {
                itemsIndexed(
                    items = carrito,
                    key = { _, (producto, _) -> producto.nombre }
                ) { index, (producto, cantidad) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = producto.nombre,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "$${"%.2f".format(producto.precio)} c/u",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = {
                                val current = carrito.getOrNull(index) ?: return@IconButton
                                if (current.second > 1) {
                                    carrito[index] = current.first to (current.second - 1)
                                } else {
                                    carrito.removeAt(index)
                                }
                            }) {
                                Text("-", style = MaterialTheme.typography.titleLarge)
                            }
                            Text(
                                text = "$cantidad",
                                modifier = Modifier.padding(horizontal = 4.dp),
                                style = MaterialTheme.typography.bodyLarge
                            )
                            IconButton(onClick = {
                                val current = carrito.getOrNull(index) ?: return@IconButton
                                carrito[index] = current.first to (current.second + 1)
                            }) {
                                Text("+", style = MaterialTheme.typography.titleLarge)
                            }
                        }
                        Text(
                            text = "$${"%.2f".format(producto.precio * cantidad)}",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Total",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "$${"%.2f".format(total)}",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(
                    value = observaciones,
                    onValueChange = onObservacionesChange,
                    label = { Text("Observaciones") },
                    placeholder = { Text("Ej: sin cebolla, extra picante...") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        val numeroPedido = (1000..9999).random()
                        onConfirmar(numeroPedido)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = carrito.isNotEmpty()
                ) {
                    Text("Confirmar Pedido")
                }
            }
        }
    }
}
