package ejerciciosClases

class Usuario(var nombre: String, var clave: String) {
    fun validar(user: String, pass: String): Boolean {
        return (user == nombre && pass == clave)
    }
}


