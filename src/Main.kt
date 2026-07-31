fun main() {

    println("====================================")
    println(" SISTEMA DE REGISTRO DE ESTUDIANTES ")
    println("====================================")

    print("Nombre: ")
    val nombre = readLine() ?: ""

    print("Edad: ")
    val edad = readLine()?.toIntOrNull() ?: 0

    println()

    println("Ingrese las tres notas")

    print("Nota 1: ")
    val n1 = readLine()?.toDoubleOrNull() ?: 0.0

    print("Nota 2: ")
    val n2 = readLine()?.toDoubleOrNull() ?: 0.0

    print("Nota 3: ")
    val n3 = readLine()?.toDoubleOrNull() ?: 0.0

    val promedio = calcularPromedio(n1, n2, n3)

    println()
    println("Estudiante: $nombre")
    println("Edad: $edad")
    println("Promedio: %.2f".format(promedio))

    if (promedio >= 3.0) {
        println("Estado: Aprobó")
    } else {
        println("Estado: Reprobó")
    }

    when {
        promedio >= 4.5 -> println("Desempeño: Excelente")
        promedio >= 4.0 -> println("Desempeño: Muy Bueno")
        promedio >= 3.0 -> println("Desempeño: Aceptable")
        else -> println("Desempeño: Debe mejorar")
    }

    println()

    val materias = listOf(
        "Programación",
        "Bases de Datos",
        "Inglés"
    )

    println("Materias inscritas:")

    for (materia in materias) {
        println("- $materia")
    }

}

fun calcularPromedio(
    nota1: Double,
    nota2: Double,
    nota3: Double
): Double {

    return (nota1 + nota2 + nota3) / 3

}