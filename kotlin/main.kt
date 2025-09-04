package ejerciciosClases

fun main() {
    val usuario = Usuario("maria", "1234")

    print("Usuario: ")
    val user = readln()
    print("Clave: ")
    val pass = readln()

    if (usuario.validar(user, pass)) {
        val vista = Vista()
        vista.iniciar()
    } else {
        println("Usuario o clave incorrectos.")
    }
}
