
package grafonodirigido;
import java.util.*;

public class GrafoNoDirigido {
    private Map<String, List<String>> adyacencia = new HashMap<>();

    public void agregarVertice(String v) {
        adyacencia.putIfAbsent(v, new ArrayList<>());
    }

    public void agregarArista(String v1, String v2) {
        adyacencia.get(v1).add(v2);
        adyacencia.get(v2).add(v1); // Para grafo no dirigido
    }

    public void mostrarGrafo() {
        for (String v : adyacencia.keySet()) {
            System.out.println(v + ": " + adyacencia.get(v));
        }
    }

    public static void main(String[] args) {
        GrafoNoDirigido grafo = new GrafoNoDirigido();
        grafo.agregarVertice("A");
        grafo.agregarVertice("B");
        grafo.agregarVertice("C");
        grafo.agregarArista("A", "B");
        grafo.agregarArista("A", "C");
        grafo.mostrarGrafo();
    }
}
