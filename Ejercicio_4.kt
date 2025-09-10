class Movie(
    val titulo: String,
    val director: String,
    val anio: Int,
    val vistas: Int
) {
    val esExitosa: Boolean
        get() = vistas >= 1000

    fun imprimirDescripcion() {
        println("$titulo, dirigida por $director, se estrenó en $anio. " +
                "Exitosa: ${if (esExitosa) "Sí" else "No"}")
    }
}

fun main() {
    val pelicula1 = Movie("Inception", "Christopher Nolan", 2010, 5000)
    val pelicula2 = Movie("Película X", "Director Y", 2022, 300)

    pelicula1.imprimirDescripcion()
    pelicula2.imprimirDescripcion()
}