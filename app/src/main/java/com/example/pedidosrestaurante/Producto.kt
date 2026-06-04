package com.example.pedidosrestaurante

data class Producto(
    val nombre: String,
    val precio: Double,
    val categoria: String,
    val disponible: Boolean
)

val productosMenu = listOf(
    Producto("Ceviche de Camarón",    12.50, "Entradas",         true),
    Producto("Tostadas de Atún",       9.99, "Entradas",         true),
    Producto("Guacamole con Totopos",  7.50, "Entradas",         false),
    Producto("Alitas BBQ",            10.00, "Entradas",         true),
    Producto("Filete a la Plancha",   18.99, "Platos Fuertes",   true),
    Producto("Pollo al Horno",        14.50, "Platos Fuertes",   true),
    Producto("Pasta Carbonara",       13.00, "Platos Fuertes",   false),
    Producto("Costillas Ahumadas",    22.00, "Platos Fuertes",   true),
    Producto("Tiramisú",               6.50, "Postres",          true),
    Producto("Helado de Vainilla",     4.99, "Postres",          true),
    Producto("Brownie con Helado",     7.00, "Postres",          false),
    Producto("Flan de Caramelo",       5.50, "Postres",          true),
)
