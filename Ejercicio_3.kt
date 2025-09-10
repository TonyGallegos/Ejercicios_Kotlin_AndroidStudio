fun main() {
    printFinalTemperature(27.0, "Celsius", "Fahrenheit") { c -> (c * 9/5) + 32 }
    printFinalTemperature(350.0, "Kelvin", "Celsius") { k -> k - 273.15 }
    printFinalTemperature(10.0, "Fahrenheit", "Kelvin") { f -> (f - 32) * 5/9 + 273.15 }
}

fun printFinalTemperature(
    initialMeasurement: Double,
    initialUnit: String,
    finalUnit: String,
    conversionFormula: (Double) -> Double
) {
    val result = conversionFormula(initialMeasurement)
    println("${String.format("%.2f", initialMeasurement)} $initialUnit son " +
            "${String.format("%.2f", result)} $finalUnit.")
}