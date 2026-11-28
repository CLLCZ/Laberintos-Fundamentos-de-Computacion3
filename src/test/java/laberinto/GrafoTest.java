package laberinto;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class GrafoTest {

    private static final String[] ALGORITMOS = {Grafo.ALG_DFS, Grafo.ALG_BFS, Grafo.ALG_DIJKSTRA};

    // laberinto chico con solución
    private static Laberinto laberintoChico() throws ArchivoInvalidoException {
        return Laberinto.desdeLineas(List.of(
                "+-+-+-+-+-+",
                "E         |",
                "+-+-+ +-+-+",
                "|         S",
                "+-+-+-+-+-+"));
    }

    // cuarto sin paredes adentro: hay muchos caminos y el DFS da muchas vueltas
    private static Laberinto cuartoAbierto() throws ArchivoInvalidoException {
        return Laberinto.desdeLineas(List.of(
                "+-------+",
                "E       |",
                "S       |",
                "|       |",
                "+-------+"));
    }

    // la salida queda encerrada, no existe camino
    private static Laberinto laberintoSinSolucion() throws ArchivoInvalidoException {
        return Laberinto.desdeLineas(List.of(
                "+-+-+-+",
                "E |   |",
                "+-+ +-+",
                "|   | S",
                "+-+-+-+"));
    }

    private static ResultadoBusqueda ejecutar(Grafo g, String algoritmo) {
        if (algoritmo.equals(Grafo.ALG_DFS)) {
            g.DFS();
        } else if (algoritmo.equals(Grafo.ALG_BFS)) {
            g.BFS();
        } else {
            g.caminoMasCorto();
        }
        return g.getResultado(algoritmo);
    }

    private static int longitud(ResultadoBusqueda r) {
        return r.getCamino().size() - 1;
    }

    // empieza en la entrada, termina en la salida, cada paso va a un vecino libre y no repite vértices
    private static void assertCaminoValido(Laberinto lab, List<Vertice> camino) {
        assertNotNull(camino, "debe haber camino");
        assertEquals(lab.getEntrada(), camino.get(0), "el camino debe empezar en la entrada");
        assertEquals(lab.getSalida(), camino.get(camino.size() - 1), "el camino debe terminar en la salida");
        Set<Integer> ids = new HashSet<>();
        for (int i = 0; i < camino.size(); i++) {
            Vertice v = camino.get(i);
            assertTrue(ids.add(v.getId()), "el camino repite el vértice " + v);
            assertTrue(lab.esTransitable(v.getFila(), v.getColumna()), "el camino pasa por una pared en " + v);
            if (i > 0) {
                Vertice anterior = camino.get(i - 1);
                int distancia = Math.abs(v.getFila() - anterior.getFila()) + Math.abs(v.getColumna() - anterior.getColumna());
                assertEquals(1, distancia, "pasos no vecinos entre " + anterior + " y " + v);
            }
        }
    }

    private static void probarCaminoValido(String algoritmo) throws ArchivoInvalidoException {
        Laberinto lab = laberintoChico();
        ResultadoBusqueda r = ejecutar(new Grafo(lab), algoritmo);
        assertTrue(r.isSolucionEncontrada(), algoritmo + " debe encontrar solución");
        assertCaminoValido(lab, r.getCamino());
    }

    // camino valido

    @Test
    public void testDFSEncuentraCamino() throws ArchivoInvalidoException {
        probarCaminoValido(Grafo.ALG_DFS);
    }

    @Test
    public void testBFSEncuentraCamino() throws ArchivoInvalidoException {
        probarCaminoValido(Grafo.ALG_BFS);
    }

    @Test
    public void testDijkstraEncuentraCamino() throws ArchivoInvalidoException {
        probarCaminoValido(Grafo.ALG_DIJKSTRA);
    }

    // largo de los caminos

    @Test
    public void testBFSYDijkstraTienenElMismoLargo() throws ArchivoInvalidoException {
        for (Laberinto lab : new Laberinto[]{laberintoChico(), cuartoAbierto()}) {
            Grafo g = new Grafo(lab);
            int bfs = longitud(ejecutar(g, Grafo.ALG_BFS));
            int dijkstra = longitud(ejecutar(g, Grafo.ALG_DIJKSTRA));
            int dfs = longitud(ejecutar(g, Grafo.ALG_DFS));
            assertEquals(bfs, dijkstra, "BFS y Dijkstra deben dar un camino mínimo del mismo largo");
            assertTrue(dfs >= bfs, "DFS no puede ser más corto que el camino mínimo");
        }
    }

    @Test
    public void testCuartoAbiertoDFSDevuelveElCaminoQueRecorrio() throws ArchivoInvalidoException {
        // el DFS da muchas vueltas (21 movimientos) aunque la salida esté pegada a la entrada (1 movimiento)
        Grafo g = new Grafo(cuartoAbierto());
        assertEquals(21, longitud(ejecutar(g, Grafo.ALG_DFS)));
        assertEquals(1, longitud(ejecutar(g, Grafo.ALG_BFS)));
        assertEquals(1, longitud(ejecutar(g, Grafo.ALG_DIJKSTRA)));
    }

    // no solución

    @Test
    public void testSinSolucionNoHayCamino() throws ArchivoInvalidoException {
        Laberinto lab = laberintoSinSolucion();
        Grafo g = new Grafo(lab);
        for (String algoritmo : ALGORITMOS) {
            ResultadoBusqueda r = ejecutar(g, algoritmo);
            assertFalse(r.isSolucionEncontrada(), algoritmo + " no debe encontrar solución");
            assertNull(r.getCamino(), algoritmo + ": sin solución el camino debe ser null");
            assertFalse(r.getVisitados().isEmpty(), algoritmo + " debe conservar la exploración");
            assertTrue(r.getVisitados().contains(lab.getEntrada()), algoritmo + " debe explorar desde la entrada");
            assertFalse(r.getVisitados().contains(lab.getSalida()), algoritmo + " no puede visitar la salida");
        }
    }

    // lista visitados

    @Test
    public void testVisitadosSinRepetirConEntradaYSalida() throws ArchivoInvalidoException {
        Laberinto lab = laberintoChico();
        Grafo g = new Grafo(lab);
        for (String algoritmo : ALGORITMOS) {
            List<Vertice> visitados = ejecutar(g, algoritmo).getVisitados();
            Set<Integer> ids = new HashSet<>();
            for (Vertice v : visitados) {
                assertTrue(ids.add(v.getId()), algoritmo + " repitió el vértice " + v);
            }
            assertEquals(lab.getEntrada(), visitados.get(0), algoritmo + " debe empezar en la entrada");
            assertEquals(lab.getSalida(), visitados.get(visitados.size() - 1), algoritmo + " debe terminar al procesar la salida");
        }
    }

    // un resultado por algoritmo

    @Test
    public void testResultadosPorAlgoritmoNoSePisan() throws ArchivoInvalidoException {
        Grafo g = new Grafo(laberintoChico());
        g.DFS();
        ResultadoBusqueda dfs = g.getResultado(Grafo.ALG_DFS);

        g.BFS();
        g.caminoMasCorto();
        assertSame(dfs, g.getResultado(Grafo.ALG_DFS), "correr BFS y Dijkstra no debe borrar el resultado de DFS");
        assertNotNull(g.getResultado(Grafo.ALG_BFS));
        assertNotNull(g.getResultado(Grafo.ALG_DIJKSTRA));
        assertNotSame(g.getResultado(Grafo.ALG_BFS), g.getResultado(Grafo.ALG_DIJKSTRA));

        // volver a correr un algoritmo reemplaza solo el suyo
        ResultadoBusqueda bfs = g.getResultado(Grafo.ALG_BFS);
        g.DFS();
        assertNotSame(dfs, g.getResultado(Grafo.ALG_DFS));
        assertSame(bfs, g.getResultado(Grafo.ALG_BFS));

        assertNull(g.getResultado("Otro"));
    }
}