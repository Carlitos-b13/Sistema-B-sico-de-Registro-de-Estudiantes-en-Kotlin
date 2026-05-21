fun main() {

    // Parte 1. Información general
    val nombreCurso = "Programación en Kotlin"
    val nombreProfesor = "Carlos Daniel"
    val maximoEstudiantes = 5

    println("Curso: $nombreCurso")
    println("Profesor: $nombreProfesor")
    println("Máximo de estudiantes: $maximoEstudiantes")

    // Parte 2. Registro de estudiantes
    val estudiantes = mutableListOf<String>()

    var contador = 1

    while (contador <= maximoEstudiantes) {

        print("Ingresa el nombre del estudiante $contador: ")
        val nombre = readLine() ?: ""

        estudiantes.add(nombre)

        contador++
    }

    println("\nLista de estudiantes registrados:")
    for (estudiante in estudiantes) {
        println(estudiante)
    }

    // Parte 3. Registro de calificaciones
    val calificaciones = mutableMapOf<String, Int>()

    println("\n--- Registro de Calificaciones ---")

    for (estudiante in estudiantes) {

        print("Ingresa la calificación de $estudiante: ")
        val calificacion = readLine()?.toIntOrNull() ?: 0

        calificaciones[estudiante] = calificacion
    }

    // Parte 4. Evaluación de estudiantes
    println("\n--- Evaluación de Estudiantes ---")

    var aprobados = 0
    var reprobados = 0
    var sumaCalificaciones = 0

    for (estudiante in estudiantes) {

        val calificacion = calificaciones[estudiante] ?: 0

        sumaCalificaciones += calificacion

        if (calificacion >= 70) {

            println("$estudiante - Calificación: $calificacion - Resultado: Aprobó")
            aprobados++

        } else {

            println("$estudiante - Calificación: $calificacion - Resultado: Reprobó")
            reprobados++
        }
    }

    // Parte 5. Uso de Sets
    val ciudades = mutableSetOf<String>()

    println("\n--- Registro de Ciudades ---")

    for (estudiante in estudiantes) {

        print("Ingresa la ciudad de origen de $estudiante: ")
        val ciudad = readLine() ?: ""

        ciudades.add(ciudad)
    }

    println("\nCiudades registradas:")
    for (ciudad in ciudades) {
        println(ciudad)
    }

    println("Cantidad total de ciudades diferentes: ${ciudades.size}")

    // Parte 6. Resultados finales
    val promedioGeneral = sumaCalificaciones.toDouble() / estudiantes.size

    println("\n===== RESULTADOS FINALES =====")

    println("Nombre del curso: $nombreCurso")
    println("Nombre del profesor: $nombreProfesor")
    println("Total de estudiantes registrados: ${estudiantes.size}")

    println("\nLista completa de estudiantes:")
    for (estudiante in estudiantes) {
        println(estudiante)
    }

    println("\nPromedio general del grupo: $promedioGeneral")
    println("Cantidad de estudiantes aprobados: $aprobados")
    println("Cantidad de estudiantes reprobados: $reprobados")
}