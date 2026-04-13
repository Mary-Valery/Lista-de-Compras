package com.gecari.listadecompras

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

// PASO 1: definir la data class

data class Producto(
    val name: String,
    val comprado: Boolean = false
)

// PASO 2: el Composable principal
@Composable
fun ListaDeCompras(modifier: Modifier = Modifier) {
    // recordar la lista de productos con estado
    var lista by remember {
        mutableStateOf(
            listOf(
                Producto("Leche"),
                Producto("Pan"),
                Producto("Huevo"),
                Producto("Café")
            )
        )
    }

    // calcular cuántos faltan
    val faltan = lista.count {!it.comprado}
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // mostrar "Faltan X de 4"

       Text("Faltan $faltan productos")

        // recorrer la lista con índice

        lista.forEachIndexed { index, producto ->
            ProductoRow(
                producto = producto,
                onComprar = {
                    lista = lista.toMutableList().also {
                        it[index] = producto.copy(comprado = true)
                    }

                }
            )
        }

        // botón de reiniciar

        Button(onClick = {
            lista = lista.map {
                it.copy(comprado = false)
            }
        }) {
            Text("Reiniciar")
        }
    }
}

// PASO 3: Composable para cada producto
/*@Composable
fun ProductoRow(producto: Producto, onComprar: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        // texto con o sin tachado
        if (!producto.comprado) {

            Text(producto.name, modifier = Modifier.weight(1f))



            Button(onClick = onComprar) {
                Text("Comprar")

            }
        } else {
            Text(
                "${producto.name}",
                style = TextStyle(textDecoration = TextDecoration.LineThrough)
            )

        }


    }
}*/

@Composable
fun ProductoRow(producto: Producto, onComprar: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = producto.name,
            modifier = Modifier.weight(1f),
            textDecoration = if (producto.comprado)
                TextDecoration.LineThrough else TextDecoration.None
        )
        if (!producto.comprado) {
            Button(onClick = onComprar) { Text("Comprar") }
        }
    }
}