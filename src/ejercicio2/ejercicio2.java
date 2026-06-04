// src/ejercicio_2/Ejercicio2.java
import java.util.*;

public class Ejercicio2 {
    
    public static void main(String[] args) {
        String[] valida = {"ABRIR_PREGUNTA(1)", "RESPONDER(1)", "GUARDAR(1)", "ABRIR_PREGUNTA(2)", "RESPONDER(2)", "VOLVER", "ENVIAR"};
        String[] invalida = {"ABRIR_PREGUNTA(1)", "ABRIR_PREGUNTA(2)", "RESPONDER(1)", "ENVIAR"};
        String[] limite = {"VOLVER"};
        
        System.out.println("Prueba 1:");
        validar(valida);
        
        System.out.println("\nPrueba 2:");
        validar(invalida);
        
        System.out.println("\nPrueba 3:");
        validar(limite);
    }
    
    static void validar(String[] acciones) {
        Queue<String> cola = new LinkedList<>(Arrays.asList(acciones));
        Stack<Integer> pila = new Stack<>();
        
        while (!cola.isEmpty()) {
            String accion = cola.poll();
            
            if (accion.startsWith("ABRIR_PREGUNTA")) {
                int num = Integer.parseInt(accion.substring(accion.indexOf("(")+1, accion.indexOf(")")));
                pila.push(num);
            }
            else if (accion.startsWith("RESPONDER")) {
                int num = Integer.parseInt(accion.substring(accion.indexOf("(")+1, accion.indexOf(")")));
                if (pila.isEmpty()) {
                    System.out.println("ERROR: No hay pregunta abierta para responder " + num);
                    return;
                }
                if (pila.peek() != num) {
                    System.out.println("ERROR: Respondio " + num + " pero esta en pregunta " + pila.peek());
                    return;
                }
            }
            else if (accion.startsWith("GUARDAR")) {
                int num = Integer.parseInt(accion.substring(accion.indexOf("(")+1, accion.indexOf(")")));
                if (pila.isEmpty()) {
                    System.out.println("ERROR: No hay pregunta abierta para guardar");
                    return;
                }
                if (pila.peek() != num) {
                    System.out.println("ERROR: Guardar " + num + " pero esta en pregunta " + pila.peek());
                    return;
                }
            }
            else if (accion.equals("VOLVER")) {
                if (pila.isEmpty()) {
                    System.out.println("ERROR: VOLVER sin preguntas abiertas");
                    return;
                }
                pila.pop();
            }
        }
        System.out.println("Traza valida");
    }
}