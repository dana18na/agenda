package com.example.agendadecontactos

class Agenda {

    private val contactos = mutableListOf<Contacto>()

    fun agregarContacto(nombre: String, numero: String) {
        val nuevoContacto = Contacto(nombre, numero)
        contactos.add(nuevoContacto)
        println("Contacto agregado con éxito.")
    }

    fun mostrarTodosLosContactos() {
        if (contactos.isEmpty()) {
            println(" No hay contactos guardados.")
        } else {
            println("Lista de contactos:")
            for (contacto in contactos) {
                println("Nombre: ${contacto.nombre}, Teléfono: ${contacto.numero}")
            }
        }
    }

    fun buscarContacto(nombre: String): Contacto? {
        for (contacto in contactos) {
            if (contacto.nombre.equals(nombre, ignoreCase = true)) {
                return contacto
            }
        }
        return null
    }
}

//funcion main
fun main() {
    val agenda = Agenda()
    var opcion: Int

    do {
        println("--- MI AGENDA ---")
        println("1. Añadir un nuevo contacto")
        println("2. Mostrar todos los contactos")
        println("3. Buscar contacto")
        println("4. Salir")
        print("Elige una opción: ")

        opcion = readln().toIntOrNull() ?: 0

        when (opcion) {
            1 -> {
                print("Ingresa el nombre del contacto: ")
                val nombre = readln()
                print("Ingresa el número de teléfono: ")
                val numero = readln()
                agenda.agregarContacto(nombre, numero)
            }
            2 -> agenda.mostrarTodosLosContactos()
            3 -> {
                print("Introduce el nombre que quieras buscar: ")
                val nombre = readln()
                val contacto = agenda.buscarContacto(nombre)

                if (contacto != null) {
                    println("Contacto encontrado -> Nombre: ${contacto.nombre}, Teléfono: ${contacto.numero}")
                } else {
                    println("No se encontró el contacto.")
                }
            }
            4 -> println("2Saliendo de la agenda...")
            else -> println("⚠ Opción no válida, intenta de nuevo.")
        }

    } while (opcion != 4)
}