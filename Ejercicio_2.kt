fun main() {
    val child = 5
    val adult = 28
    val senior = 87

    val isMonday = true

    println("El precio de la entrada de cine para una persona mayor de $child is \$${ticketPrice(child, isMonday)}.")
    println("El precio de la entrada de cine para una persona mayor de $adult is \$${ticketPrice(adult, isMonday)}.")
    println("El precio de la entrada de cine para una persona mayor de $senior is \$${ticketPrice(senior, isMonday)}.")
}

fun ticketPrice(age: Int, isMonday: Boolean): Int {
    return when {
        age < 0 || age > 100 -> -1
        age <= 12 -> 15
        age in 13..60 -> if (isMonday) 25 else 30
        age >= 61 -> 20
        else -> -1
    }
}