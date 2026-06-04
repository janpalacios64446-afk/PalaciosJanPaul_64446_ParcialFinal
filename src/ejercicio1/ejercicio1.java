import java.util.*;

public class Ejercicio1 {
    
    static class Solicitud {
        int id;
        int codigo;
        String tipo;
        String prioridad;
        String fecha;
        String estado;
        
        Solicitud(int id, int codigo, String tipo, String prioridad, String fecha, String estado) {
            this.id = id;
            this.codigo = codigo;
            this.tipo = tipo;
            this.prioridad = prioridad;
            this.fecha = fecha;
            this.estado = estado;
        }
        
        public String toString() {
            return "[" + id + ", " + codigo + ", " + tipo + ", " + prioridad + ", " + fecha + ", " + estado + "]";
        }
    }
    
    public static void main(String[] args) {
        ArrayList<Solicitud> lista = new ArrayList<>();
        lista.add(new Solicitud(101, 20241001, "homologacion", "media", "2026-06-01", "activa"));
        lista.add(new Solicitud(102, 20241002, "cancelacion", "alta", "2026-06-01", "activa"));
        lista.add(new Solicitud(101, 20241001, "homologacion", "media", "2026-06-01", "activa"));
        lista.add(new Solicitud(103, 20241003, "supletorio", "alta", "2026-06-02", "cancelada"));
        lista.add(new Solicitud(104, 20241004, "reingreso", "baja", "2026-06-02", "activa"));
        lista.add(new Solicitud(105, 20241005, "validacion", "alta", "2026-06-03", "activa"));
        
        ArrayList<Solicitud> sinDuplicados = new ArrayList<>();
        HashSet<Integer> idsVistos = new HashSet<>();
        for (Solicitud s : lista) {
            if (!idsVistos.contains(s.id)) {
                idsVistos.add(s.id);
                sinDuplicados.add(s);
            }
        }
        
        ArrayList<Solicitud> sinCanceladas = new ArrayList<>();
        for (Solicitud s : sinDuplicados) {
            if (!s.estado.equals("cancelada")) {
                sinCanceladas.add(s);
            }
        }
        
        ArrayList<Solicitud> altas = new ArrayList<>();
        ArrayList<Solicitud> otras = new ArrayList<>();
        for (Solicitud s : sinCanceladas) {
            if (s.prioridad.equals("alta")) {
                altas.add(s);
            } else {
                otras.add(s);
            }
        }
        
        ArrayList<Solicitud> finalLista = new ArrayList<>();
        finalLista.addAll(altas);
        finalLista.addAll(otras);
        
        System.out.println("Resultado final:");
        for (Solicitud s : finalLista) {
            System.out.println(s);
        }
    }
}