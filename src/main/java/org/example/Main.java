package org.example;


import org.example.transporte.*;
/*
* El polimorfismo es un principio de la programación orientada a objetos que permite que distintas clases hijas
* compartan una misma interfaz o clase abstracta, pero implementen su comportamiento de manera específica.
* Gracias a esto, el sistema puede ampliarse fácilmente sin la necesidad de modificar el código existente. Por ejemplo,
* si ya existen clases como Bicicleta o Motocicleta, es posible crear una nueva clase Automóvil que herede de Vehiculo e implemente
* sus propios métodos. El resto del sistema seguirá funcionando sin cambios, ya que trata a todos los objetos como
* Vehiculo. Así, el polimorfismo favorece la versatilidad, flexibilidad, la reutilización y el mantenimiento.
* */

public class Main {
    public static void main(String[] args) {
        Vehiculo auto = new Automovil("Toyota", "Corolla", 2020, 40.0);
        Vehiculo bici = new Bicicleta("Trek", "Mountain", 2022, 21);
        Vehiculo moto = new Motocicleta("Honda", "CBR", 2023, 600, 15.0);

        System.out.println("--- PRUEBA INDIVIDUAL DE VEHÍCULOS ---\n");

        // Probar automóvil
        System.out.println("AUTOMÓVIL:");
        auto.mover();
        System.out.println(auto.obtenerDetalles());
        ((Combustible) auto).recargarCombustible();
        System.out.println("Nivel de combustible: " + ((Combustible) auto).obtenerNivelCombustible());
        ((Mantenimiento) auto).realizarMantenimiento();

        System.out.println("\nBICICLETA:");
        bici.mover();
        System.out.println(bici.obtenerDetalles());

        System.out.println("\nMOTOCICLETA:");
        moto.mover();
        System.out.println(moto.obtenerDetalles());
        ((Combustible) moto).recargarCombustible();
        System.out.println("Nivel de combustible: " + ((Combustible) moto).obtenerNivelCombustible());
        ((Mantenimiento) moto).realizarMantenimiento();

        // Crear arreglo de vehículos para demostrar polimorfismo avanzado
        Vehiculo[] vehiculos = {
                new Automovil("Ford", "Focus", 2021, 35.0),
                new Bicicleta("Giant", "Escape", 2023, 18),
                new Motocicleta("Yamaha", "R6", 2022, 600, 12.0),
                new Automovil("BMW", "X3", 2023, 45.0)
        };

        // Probar polimorfismo avanzado usando la clase utilitaria
        GestorVehiculos.procesarVehiculos(vehiculos);

        System.out.println("\n=== PROGRAMA FINALIZADO ===");
    }
}