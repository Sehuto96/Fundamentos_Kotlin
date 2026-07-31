# Fundamentos de Kotlin - Sistema de Registro de Estudiantes

## Objetivo

El objetivo de este proyecto es aplicar y demostrar los principales fundamentos del lenguaje de programación **Kotlin** mediante el desarrollo de una aplicación de consola que permite registrar la información de un estudiante, calcular su promedio académico y determinar su estado de aprobación.

Este ejercicio práctico fue desarrollado con fines académicos para comprender la sintaxis básica de Kotlin y el uso de estructuras fundamentales como variables, tipos de datos, entrada de información, funciones, condicionales, listas y ciclos.

---

# Conceptos de Kotlin utilizados

## 1. Variables (`val` y `var`)

Las variables permiten almacenar información durante la ejecución del programa.

* **`val`** crea una variable cuyo valor no puede modificarse.
* **`var`** crea una variable cuyo valor sí puede cambiar.

Ejemplo:

```kotlin
val nombre = "Sebastián"
var edad = 20
edad = 21
```

---

## 2. Tipos de datos

Kotlin utiliza diferentes tipos de datos para almacenar información.

| Tipo    | Descripción       | Ejemplo     |
| ------- | ----------------- | ----------- |
| String  | Texto             | "Sebastián" |
| Int     | Número entero     | 25          |
| Double  | Número decimal    | 4.5         |
| Boolean | Verdadero o falso | true        |

---

## 3. Entrada de datos

La función `readLine()` permite leer la información que escribe el usuario desde el teclado.

Ejemplo:

```kotlin
print("Nombre: ")
val nombre = readLine() ?: ""
```

Se utiliza el operador `?:` para evitar errores cuando el usuario no ingresa ningún dato.

---

## 4. Conversión de datos

Los datos ingresados por teclado son de tipo texto, por lo que es necesario convertirlos al tipo adecuado.

Ejemplo:

```kotlin
val edad = readLine()?.toIntOrNull() ?: 0
```

`toIntOrNull()` intenta convertir el texto en un número entero. Si no es posible, devuelve `null`, y gracias al operador `?:` se asigna el valor `0`.

---

## 5. Funciones

Las funciones permiten organizar y reutilizar el código.

En este proyecto se utiliza una función para calcular el promedio del estudiante.

```kotlin
fun calcularPromedio(nota1: Double, nota2: Double, nota3: Double): Double {
    return (nota1 + nota2 + nota3) / 3
}
```

---

## 6. Condicionales

Las estructuras condicionales permiten tomar decisiones dependiendo del resultado de una condición.

Ejemplo con `if`:

```kotlin
if (promedio >= 3.0) {
    println("Aprobó")
} else {
    println("Reprobó")
}
```

También se utiliza `when` para clasificar el desempeño académico del estudiante.

---

## 7. Listas

Una lista permite almacenar varios elementos del mismo tipo.

Ejemplo:

```kotlin
val materias = listOf(
    "Programación",
    "Bases de Datos",
    "Inglés"
)
```

---

## 8. Ciclo `for`

El ciclo `for` permite recorrer todos los elementos de una lista.

```kotlin
for (materia in materias) {
    println(materia)
}
```

---

## 9. String Templates

Los String Templates permiten insertar variables dentro de un texto utilizando el símbolo `$`.

Ejemplo:

```kotlin
println("Nombre del estudiante: $nombre")
```

---

# Funcionamiento del programa

El programa realiza el siguiente proceso:

1. Solicita el nombre del estudiante.
2. Solicita la edad.
3. Solicita las tres notas.
4. Calcula el promedio.
5. Determina si el estudiante aprobó o reprobó.
6. Clasifica el desempeño utilizando la estructura `when`.
7. Muestra las materias registradas utilizando una lista y un ciclo `for`.

---

# Diagrama de flujo

```text
Inicio
   │
   ▼
Ingresar nombre
   │
   ▼
Ingresar edad
   │
   ▼
Ingresar tres notas
   │
   ▼
Calcular promedio
   │
   ▼
¿Promedio ≥ 3.0?
   │
 ┌─Sí──────────No─┐
 ▼                ▼
Aprobó        Reprobó
   │
   ▼
Clasificar desempeño
   │
   ▼
Mostrar materias
   │
   ▼
Fin
```

---


# Ejemplo de ejecución

```text
====================================
 SISTEMA DE REGISTRO DE ESTUDIANTES
====================================

Nombre: Sebastián
Edad: 24

Ingrese las tres notas

Nota 1: 4.5
Nota 2: 3.8
Nota 3: 4.2

Estudiante: Sebastián
Edad: 24
Promedio: 4.17

Estado: Aprobó

Desempeño: Muy Bueno

Materias inscritas:
- Programación
- Bases de Datos
- Inglés
```

---

# Explicación del código

El programa está dividido en dos partes principales:

### Función `main()`

Es la función principal del programa. Se encarga de:

* Solicitar los datos al usuario.
* Llamar a la función que calcula el promedio.
* Mostrar los resultados.
* Evaluar el estado del estudiante.
* Recorrer la lista de materias y mostrarlas en pantalla.

### Función `calcularPromedio()`

Recibe tres notas como parámetros y devuelve el promedio utilizando la fórmula:

```text
Promedio = (Nota1 + Nota2 + Nota3) / 3
```

Gracias a esta función, el código es más organizado y reutilizable.

---

# Conclusiones

* Kotlin ofrece una sintaxis clara, moderna y fácil de aprender para desarrollar aplicaciones.
* El uso de funciones permite escribir código organizado, reutilizable y fácil de mantener.
* Las estructuras condicionales y los ciclos facilitan la toma de decisiones y el procesamiento de datos.
* Las listas permiten almacenar y recorrer múltiples elementos de forma sencilla.
* Este proyecto permitió poner en práctica los fundamentos básicos de Kotlin mediante un ejercicio práctico que integra los conceptos más importantes vistos en clase.

---

# Herramientas utilizadas

* Kotlin
* IntelliJ IDEA
* Git
* GitHub


**Integrantes del grupo:**

* Kevin Marin 
* Brandon Maldonado
* Juan Pablo Velez
* Sebastian Hurtado
