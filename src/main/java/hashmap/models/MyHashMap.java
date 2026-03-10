package java.hashmap.models;

public class MyHashMap {
    private Node[] table;
    private int size;

    public MyHashMap(int size) {
        this.size = size;
        this.table = new Node[size];
    }

    public int generarHash(String key) {
        int hash = 0;

        for (int i = 0; i < key.length(); i++) {
            hash += key.charAt(i);
        }

        return hash % size;
    }

    public void put(String key, String value) {
        int index = generarHash(key);
        Node newNode = new Node(key, value);

        if (table[index] == null) {
            table[index] = newNode;
            return;
        }

        Node current = table[index];

        while (true) {
            if (current.getKey().equals(key)) {
                current.setValue(value);
                return;
            }

            if (current.getNext() == null) {
                current.setNext(newNode);
                return;
            }

            current = current.getNext();
        }
    }

    public String get(String key) {
        int index = generarHash(key);
        Node current = table[index];

        while (current != null) {
            if (current.getKey().equals(key)) {
                return current.getValue();
            }
            current = current.getNext();
        }

        return null;
    }

    public void printTable() {
        for (int i = 0; i < size; i++) {
            System.out.print("Índice " + i + ": ");
            Node current = table[i];

            if (current == null) {
                System.out.println("vacío");
                continue;
            }

            while (current != null) {
                System.out.print("[" + current.getKey() + " -> " + current.getValue() + "]");

                if (current.getNext() != null) {
                    System.out.print(" -> ");
                }

                current = current.getNext();
            }

            System.out.println();
        }
    }
}