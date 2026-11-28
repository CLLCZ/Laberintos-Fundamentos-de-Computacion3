package laberinto;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LectorLaberintoTest {

    // el rechazo debe lanzar ArchivoInvalidoException y explicar el motivo
    private static void assertRechazado(List<String> lineas) {
        ArchivoInvalidoException e = assertThrows(ArchivoInvalidoException.class,
                () -> Laberinto.desdeLineas(lineas));
        assertNotNull(e.getMessage(), "el rechazo debe explicar el motivo");
        assertFalse(e.getMessage().isEmpty(), "el rechazo debe explicar el motivo");
    }

    // laberintos invalidos y DE PRUEBAS, no requieren ruta

    @Test
    public void testArchivoValidoConMarcasEyS() throws ArchivoInvalidoException {
        Laberinto lab = Laberinto.desdeLineas(List.of(
                "+-+-+-+",
                "E     |",
                "+-+-+ +",
                "|     S",
                "+-+-+-+"));
        assertEquals(5, lab.getFilas());
        assertEquals(7, lab.getColumnas());
        assertEquals(1, lab.getEntrada().getFila());
        assertEquals(0, lab.getEntrada().getColumna());
        assertEquals(3, lab.getSalida().getFila());
        assertEquals(6, lab.getSalida().getColumna());
    }

    @Test
    public void testDosHuecosEnElBordeSonEntradaYSalidaEnOrden() throws ArchivoInvalidoException {
        // se recorre de arriba abajo y de izquierda a derecha: el primero es la entrada y el segundo la salida
        Laberinto lab = Laberinto.desdeLineas(List.of(
                "+ +-+",
                "|   |",
                "+-+ +"));
        assertEquals(0, lab.getEntrada().getFila());
        assertEquals(1, lab.getEntrada().getColumna());
        assertEquals(2, lab.getSalida().getFila());
        assertEquals(3, lab.getSalida().getColumna());
    }

    @Test
    public void testDosEsquinasLibresSonDosHuecos() throws ArchivoInvalidoException {
        Laberinto lab = Laberinto.desdeLineas(List.of(
                " -+-+",
                "|   |",
                "+-+- "));
        assertEquals(0, lab.getEntrada().getFila());
        assertEquals(0, lab.getEntrada().getColumna());
        assertEquals(2, lab.getSalida().getFila());
        assertEquals(4, lab.getSalida().getColumna());
    }

    @Test
    public void testNumeralSeTrataComoEspacio() throws ArchivoInvalidoException {
        Laberinto lab = Laberinto.desdeLineas(List.of(
                "+-+-+-+",
                "E # # S",
                "+-+-+-+"));
        assertTrue(lab.esTransitable(1, 2));
        assertTrue(lab.esTransitable(1, 4));
        Grafo g = new Grafo(lab);
        g.BFS();
        assertTrue(g.getResultado(Grafo.ALG_BFS).isSolucionEncontrada());
    }

    // archivos que SE DEBEN RECHAZAR

    @Test
    public void testArchivoInexistente() {
        ArchivoInvalidoException e = assertThrows(ArchivoInvalidoException.class,
                () -> LectorLaberinto.cargar("no_existe/laberinto_inexistente.txt"));
        assertFalse(e.getMessage().isEmpty(), "el rechazo debe explicar el motivo");
    }

    @Test
    public void testArchivoVacio() {
        assertRechazado(List.of());
    }

    @Test
    public void testRenglonesDeDistintaLongitud() {
        assertRechazado(List.of(
                "+-+-+",
                "|  |",
                "+-+-+"));
    }

    @Test
    public void testCaracterInvalido() {
        assertRechazado(List.of(
                "+-+-+",
                "| x |",
                "+ + +"));
    }

    @Test
    public void testTabulacionNoSustituyeEspacio() {
        assertRechazado(List.of(
                "+-+-+",
                "|\t  |",
                "+ +-+"));
    }

    @Test
    public void testEntradaSinSalida() {
        assertRechazado(List.of(
                "+-+-+",
                "|E  |",
                "+-+-+"));
    }

    @Test
    public void testDosEntradas() {
        assertRechazado(List.of(
                "+-+-+-+-+",
                "|E  E  S|",
                "+-+-+-+-+"));
    }

    @Test
    public void testCeroHuecosEnElBorde() {
        assertRechazado(List.of(
                "+-+-+",
                "|   |",
                "+-+-+"));
    }

    @Test
    public void testUnSoloHuecoEnElBorde() {
        assertRechazado(List.of(
                "+ +-+",
                "|   |",
                "+-+-+"));
    }

    @Test
    public void testTresHuecosEnElBorde() {
        assertRechazado(List.of(
                "+ +-+",
                "|   |",
                "+ + +"));
    }

    @Test
    public void testUnaEsquinaLibreCuentaComoUnSoloHueco() {
        assertRechazado(List.of(
                " -+-+",
                "|   |",
                "+-+-+"));
    }
}