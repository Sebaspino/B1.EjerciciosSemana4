package com.example;

public class Main {
    public static void main(String[] args) {
        // INSTANCIAR LAS CLASES
        computador pc1 = new computador(1500000, "dell", "Windows", 550, 4, "Escritorio");
        computador pc2 = new computador(1250000, "HP", "Windows", 550, 4, "Portatil");

        estudiante e1 = new estudiante("Maria", "Perez", "1020", 25, "tecnico en software", 3);
        estudiante e2 = new estudiante("Jose", "Montoya", "1050", 32, "tecnico en software", 1);

        parqueadero parqueo1 = new parqueadero(500, true, "sotano", true, true, false);
        parqueadero parqueo2 = new parqueadero(200, true, "piso 5", true, false, true);

        // IMPRESION
        System.out.println("--- Objetos de la clase computador ---");
        System.out.println(pc1);
        System.out.println(pc2);
        
        System.out.println("\n--- Objetos de la clase estudiante ---");
        System.out.println(e1);
        System.out.println(e2);

        System.out.println("\n--- Objetos de la clase parqueadero ---");
        System.out.println(parqueo1);
        System.out.println(parqueo2);
    }
}