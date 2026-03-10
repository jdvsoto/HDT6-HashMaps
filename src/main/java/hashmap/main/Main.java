package java.hashmap.main;

import java.hashmap.models.MyHashMap;

public class Main {
    public static void main(String[] args) {
        System.out.println("HDT6 - HashMaps");

        MyHashMap map = new MyHashMap(5);

        map.put("México", "Ciudad de México");
        map.put("Colombia", "Bogotá");
        map.put("Argentina", "Buenos Aires");
        map.put("Perú", "Lima");
        map.put("Chile", "Santiago");
        map.put("Brasil", "Brasilia");

        System.out.println("\nBuscar elementos:");
        System.out.println("México -> " + map.get("México"));
        System.out.println("Colombia -> " + map.get("Colombia"));
        System.out.println("Argentina -> " + map.get("Argentina"));
        System.out.println("Perú -> " + map.get("Perú"));
        System.out.println("Chile -> " + map.get("Chile"));
        System.out.println("Brasil -> " + map.get("Brasil"));
        System.out.println("España -> " + map.get("España")); // No existe

        System.out.println("\nEstado completo de la tabla:");
        map.printTable();
    }
}
