
package ejerciciosClases

// ===== Ejercicio 1: Círculo =====
class Circulo(var radio: Double) {
    fun calcularArea(): Double {
        return Math.PI * radio * radio
    }

    fun calcularPerimetro(): Double {
        return 2 * Math.PI * radio
    }
}

// ===== Ejercicio 2: Estudiante =====
class Estudiante(var nombre: String, var nota: Double) {
    fun aprobar(): String {
        if (nota >= 3.0) {
            return "$nombre aprobó con nota $nota"
        } else {
            return "$nombre reprobó con nota $nota"
        }
    }
}

// ===== Ejercicio 3: Cuenta bancaria =====
class CuentaBancaria(var titular: String, var saldo: Double) {
    fun movimientos(): String {
        print("Depósito: ")
        val deposito = readln().toDouble()
        saldo = saldo + deposito

        print("Retiro: ")
        val retiro = readln().toDouble()
        if (retiro <= saldo) {
            saldo = saldo - retiro
        } else {
            return "Fondos insuficientes."
        }

        return "Saldo final de $titular: $saldo"
    }
}

// ===== Ejercicio 4: Producto =====
class Producto(var nombre: String, var precio: Int)

// ===== Ejercicio 5: Libro antiguo =====
class EsAntiguo(var titulo: String, var autor: String, var anio: Int) {
    fun verificacion(): String {
        if (anio < 2000) {
            return "El libro '$titulo' de $autor es antiguo"
        } else {
            return "El libro '$titulo' de $autor no es antiguo"
        }
    }
}

// ===== Ejercicio 6: Contactos =====
object Contacto {
    var lista = mutableListOf<Pair<String, String>>()

    fun registrar(nombre: String, telefono: String) {
        lista.add(Pair(nombre, telefono))
    }

    fun mostrarContactos() {
        println("\nContactos registrados:")
        for (c in lista) {
            println("${c.first} - ${c.second}")
        }
    }
}

// ===== Vista (menú) =====
class Vista {
    fun iniciar() {
        var salir = false

        while (!salir) {
            println("\nMENÚ DE EJERCICIOS")
            println("1. Círculo")
            println("2. Estudiante")
            println("3. Cuenta bancaria")
            println("4. Productos")
            println("5. Libro antiguo")
            println("6. Contactos")
            println("7. Salir")
            print("Opción: ")

            val opcion = readln().toInt()

            when (opcion) {
                1 -> {
                    print("Radio: ")
                    val circulo = Circulo(readln().toDouble())
                    println("Área: ${circulo.calcularArea()}")
                    println("Perímetro: ${circulo.calcularPerimetro()}")
                }
                2 -> {
                    print("Nombre: ")
                    val nombre = readln()
                    print("Nota: ")
                    val nota = readln().toDouble()
                    val estudiante = Estudiante(nombre, nota)
                    println(estudiante.aprobar())
                }
                3 -> {
                    print("Titular: ")
                    val titular = readln()
                    print("Saldo inicial: ")
                    val saldo = readln().toDouble()
                    val cuenta = CuentaBancaria(titular, saldo)
                    println(cuenta.movimientos())
                }
                4 -> {
                    print("Cantidad de productos: ")
                    val n = readln().toInt()
                    var total = 0
                    for (i in 1..n) {
                        print("Nombre: ")
                        val nombre = readln()
                        print("Precio: ")
                        val precio = readln().toInt()
                        println("Producto $i: $nombre - $precio")
                        total = total + precio
                    }
                    println("Total de la compra: $total")
                }
                5 -> {
                    print("Título: ")
                    val titulo = readln()
                    print("Autor: ")
                    val autor = readln()
                    print("Año: ")
                    val anio = readln().toInt()
                    val libro = EsAntiguo(titulo, autor, anio)
                    println(libro.verificacion())
                }
                6 -> {
                    for (i in 1..5) {
                        print("Nombre: ")
                        val nombre = readln()
                        print("Teléfono: ")
                        val telefono = readln()
                        Contacto.registrar(nombre, telefono)
                    }
                    Contacto.mostrarContactos()
                }
                7 -> salir = true
                else -> println("Opción inválida")
            }
        }
    }
}
