// src/ejercicio_4/Ejercicio4.java
import java.util.*;

public class Ejercicio4 {
    
    static class Evaluacion {
        String codigo;
        int estudiantes;
        String franja;
        boolean requierePC;
        
        Evaluacion(String codigo, int estudiantes, String franja, boolean requierePC) {
            this.codigo = codigo;
            this.estudiantes = estudiantes;
            this.franja = franja;
            this.requierePC = requierePC;
        }
    }
    
    static class Sala {
        String codigo;
        int capacidad;
        ArrayList<String> franjas;
        boolean tienePC;
        
        Sala(String codigo, int capacidad, ArrayList<String> franjas, boolean tienePC) {
            this.codigo = codigo;
            this.capacidad = capacidad;
            this.franjas = franjas;
            this.tienePC = tienePC;
        }
        
        boolean disponible(String franja) {
            return franjas.contains(franja);
        }
    }
    
    public static void main(String[] args) {
        ArrayList<Evaluacion> evaluaciones = new ArrayList<>();
        evaluaciones.add(new Evaluacion("EDA", 30, "18:00-20:00", true));
        evaluaciones.add(new Evaluacion("BD", 25, "18:00-20:00", true));
        evaluaciones.add(new Evaluacion("CALC", 40, "20:00-22:00", false));
        
        ArrayList<Sala> salas = new ArrayList<>();
        salas.add(new Sala("A101", 35, new ArrayList<>(Arrays.asList("18:00-20:00", "20:00-22:00")), true));
        salas.add(new Sala("A102", 30, new ArrayList<>(Arrays.asList("18:00-20:00")), true));
        salas.add(new Sala("B201", 50, new ArrayList<>(Arrays.asList("20:00-22:00")), false));
        
        HashMap<String, String> asignacion = new HashMap<>();
        boolean encontro = backtrack(evaluaciones, salas, 0, asignacion);
        
        if (encontro) {
            System.out.println("Solucion encontrada:");
            for (Evaluacion e : evaluaciones) {
                System.out.println(e.codigo + " -> Sala " + asignacion.get(e.codigo));
            }
        } else {
            System.out.println("No hay solucion");
        }
        
        System.out.println("\nCaso sin solucion:");
        ArrayList<Evaluacion> evalsImposible = new ArrayList<>();
        evalsImposible.add(new Evaluacion("MEGA", 100, "18:00-20:00", true));
        ArrayList<Sala> salasLimite = new ArrayList<>();
        salasLimite.add(new Sala("X1", 50, new ArrayList<>(Arrays.asList("18:00-20:00")), true));
        
        HashMap<String, String> asig2 = new HashMap<>();
        boolean encontro2 = backtrack(evalsImposible, salasLimite, 0, asig2);
        System.out.println(encontro2 ? "Hay solucion" : "No hay solucion");
    }
    
    static boolean backtrack(ArrayList<Evaluacion> evals, ArrayList<Sala> salas, int idx, HashMap<String, String> asignacion) {
        if (idx == evals.size()) return true;
        
        Evaluacion actual = evals.get(idx);
        
        for (Sala sala : salas) {
            boolean valida = true;
            
            if (sala.capacidad < actual.estudiantes) valida = false;
            if (!sala.disponible(actual.franja)) valida = false;
            if (actual.requierePC && !sala.tienePC) valida = false;
            
            for (String evalAsignada : asignacion.keySet()) {
                String salaAsignada = asignacion.get(evalAsignada);
                if (salaAsignada.equals(sala.codigo)) {
                    for (Evaluacion e : evals) {
                        if (e.codigo.equals(evalAsignada) && e.franja.equals(actual.franja)) {
                            valida = false;
                            break;
                        }
                    }
                }
            }
            
            if (valida) {
                asignacion.put(actual.codigo, sala.codigo);
                if (backtrack(evals, salas, idx + 1, asignacion)) {
                    return true;
                }
                asignacion.remove(actual.codigo);
            }
        }
        return false;
    }
}