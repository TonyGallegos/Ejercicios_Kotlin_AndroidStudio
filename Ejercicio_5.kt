fun main() {
    val amanda = Person(nombre = "Amanda", edad = 35, pasatiempo = "jugar tenis", referente = null)
    val atiqah = Person(nombre = "Atiqah", edad = 28, pasatiempo = "escalar", referente = amanda)

    amanda.mostrarPerfil()
    atiqah.mostrarPerfil()
}

class Person(val nombre: String, val edad: Int, val pasatiempo: String?, val referente: Person?) {
    fun mostrarPerfil() {
        println("Nombre: $nombre")
        println("Edad: $edad")

        if (pasatiempo != null) {
            print("Le gusta $pasatiempo. ")
        }

        if (referente != null) {
            println("Tiene como referente a ${referente.nombre}, a quien le gusta ${referente.pasatiempo}.")
        } else {
            println("No tiene referente.")
        }
        println()
    }
}
