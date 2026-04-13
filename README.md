# Lista de Compras

App Android de lista de compras interactiva construida con Jetpack Compose.

## Funcionalidades

- Lista de 4 productos: Leche, Pan, Huevos y Café
- Marcar productos como comprados con un botón
- Texto tachado para productos ya comprados
- Contador de productos pendientes en tiempo real
- Botón para reiniciar toda la lista

## Lo que aprendí construyendo este proyecto

- Manejo de estado en Compose con `remember` y `mutableStateOf`
- Actualizar un elemento específico de una lista inmutable con `copy()`
- Patrón `toMutableList().also { it[index] = elemento.copy(...) }`
- Separación de Composables — un componente por responsabilidad
- `forEachIndexed` para recorrer listas cuando necesito el índice

## Tecnologías

- Kotlin 2.0.21
- Jetpack Compose
- Material3
- Android Studio Otter

## Parte del plan de estudios

Proyecto de práctica — Mes 1, Lección 3.  
Plan de 8 meses para obtener empleo como Junior Android Developer.
