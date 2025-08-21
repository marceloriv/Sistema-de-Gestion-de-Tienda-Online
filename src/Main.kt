// TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    var compraFinalizada = false
    var inventario =
        mutableMapOf<String, Int>(
            "Laptop" to 4,
            "Mouse" to 16,
            "Teclado" to 12,
            "Monitor" to 6,
            "Webcam" to 5
        )

    println("\tProductos Disponibles")
    for ((producto, valor) in inventario.entries) {
        println(("Producto: $producto - Stock: $valor"))
    }

    while (!compraFinalizada) {

        print("Ingrese el producto a comprar (Escriba 'salir' para terminar): ")
        var productoCompra = readLine()?.trim()

        if (productoCompra.equals("Salir", ignoreCase = true)) {
            compraFinalizada = true
            println("Gracias por su compra")
        } else if (productoCompra in inventario) {
            println("Tu producto es : $productoCompra")
            print("Ingrese la cantidad a comprar: ")
            val cantidadEntrada = readLine()?.trim()
            val cantidadCompra = cantidadEntrada?.toInt() ?: 0
            println("el stock actual es : ${inventario[productoCompra]}")
        } else {
            println("Producto no encontrado. Por favor, elige un producto de la lista")
        }
    }
}
