// src/ejercicio_3/Ejercicio3.java
import java.util.*;

public class Ejercicio3 {
    
    static class Nodo {
        String nombre;
        String tipo;
        ArrayList<Nodo> hijos;
        
        Nodo(String nombre, String tipo) {
            this.nombre = nombre;
            this.tipo = tipo;
            this.hijos = new ArrayList<>();
        }
    }
    
    public static void main(String[] args) {
        Nodo programa = new Nodo("Ingenieria", "programa");
        
        Nodo semestre = new Nodo("Semestre 1", "semestre");
        Nodo curso1 = new Nodo("Programacion", "curso");
        Nodo unidad1 = new Nodo("Introduccion", "unidad");
        Nodo actividad1 = new Nodo("Taller 1", "actividad");
        Nodo actividad2 = new Nodo("Quiz 1", "actividad");
        Nodo curso2 = new Nodo("Matematicas", "curso");
        Nodo unidad2 = new Nodo("Funciones", "unidad");
        Nodo actividad3 = new Nodo("Taller 2", "actividad");
        
        unidad1.hijos.add(actividad1);
        unidad1.hijos.add(actividad2);
        curso1.hijos.add(unidad1);
        unidad2.hijos.add(actividad3);
        curso2.hijos.add(unidad2);
        semestre.hijos.add(curso1);
        semestre.hijos.add(curso2);
        programa.hijos.add(semestre);
        
        System.out.println("Estructura:");
        imprimir(programa, 0);
        
        System.out.println("\nTotal actividades: " + contarActividades(programa));
        System.out.println("Profundidad maxima: " + profundidad(programa, 1));
        System.out.println("Buscar 'Quiz 1': " + buscar(programa, "Quiz 1"));
        System.out.println("Buscar 'Taller 5': " + buscar(programa, "Taller 5"));
    }
    
    static int contarActividades(Nodo n) {
        if (n.tipo.equals("actividad")) return 1;
        int total = 0;
        for (Nodo hijo : n.hijos) {
            total += contarActividades(hijo);
        }
        return total;
    }
    
    static int profundidad(Nodo n, int nivel) {
        if (n.hijos.isEmpty()) return nivel;
        int maximo = nivel;
        for (Nodo hijo : n.hijos) {
            maximo = Math.max(maximo, profundidad(hijo, nivel + 1));
        }
        return maximo;
    }
    
    static boolean buscar(Nodo n, String nombre) {
        if (n.tipo.equals("actividad") && n.nombre.equals(nombre)) return true;
        for (Nodo hijo : n.hijos) {
            if (buscar(hijo, nombre)) return true;
        }
        return false;
    }
    
    static void imprimir(Nodo n, int nivel) {
        for (int i = 0; i < nivel; i++) System.out.print("  ");
        System.out.println(n.tipo + ": " + n.nombre);
        for (Nodo hijo : n.hijos) {
            imprimir(hijo, nivel + 1);
        }
    }
}