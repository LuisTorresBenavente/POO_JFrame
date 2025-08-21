package org.example;

public class Main {
    public static void main(String[] args) {
        Persona persona1 = new Persona("Luis", 20);

        persona1.mostrarInformacion();
        persona1.saludar("María");

        if (persona1.esMayorDeEdad()) {
            System.out.println(persona1.getNombre() + " es mayor de edad.");
        } else {
            System.out.println(persona1.getNombre() + " es menor de edad.");
        }
    }
}
