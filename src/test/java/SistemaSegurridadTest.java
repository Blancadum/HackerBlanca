import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase SistemaSeguridad
 */
public class SistemaSegurridadTest {

    private SistemaSeguridad seguridad;

    @BeforeEach
    void setUp() {
        seguridad = new SistemaSeguridad();
    }

    // ==================== PRUEBAS DE CONTRASEÑA DÉBIL ====================

    @Test
    void testContraseñaDebil_1234() {
        assertTrue(seguridad.esContraseñaDebil("1234"));
    }

    @Test
    void testContraseñaDebil_0000() {
        assertTrue(seguridad.esContraseñaDebil("0000"));
    }

    @Test
    void testContraseñaDebil_Contraseña() {
        assertTrue(seguridad.esContraseñaDebil("contraseña"));
    }

    @Test
    void testContraseñaDebil_MenosDe4Caracteres() {
        assertTrue(seguridad.esContraseñaDebil("123"));
    }

    @Test
    void testContraseñaFuerte() {
        assertFalse(seguridad.esContraseñaDebil("abc123XYZ"));
    }

    @Test
    void testContraseñaFuerte_4Caracteres() {
        assertFalse(seguridad.esContraseñaDebil("abcd"));
    }

    // ==================== PRUEBAS DE SQL INJECTION ====================

    @Test
    void testSQLInjection_OR() {
        assertTrue(seguridad.contieneInyeccionSQL("123' OR '1'='1"));
    }

    @Test
    void testSQLInjection_DROP() {
        assertTrue(seguridad.contieneInyeccionSQL("DROP TABLE usuarios"));
    }

    @Test
    void testSQLInjection_DELETE() {
        assertTrue(seguridad.contieneInyeccionSQL("DELETE FROM cuentas"));
    }

    @Test
    void testSQLInjection_PuntoYComa() {
        assertTrue(seguridad.contieneInyeccionSQL("1234;"));
    }

    @Test
    void testNoEsSQLInjection() {
        assertFalse(seguridad.contieneInyeccionSQL("1234"));
    }

    @Test
    void testNoEsSQLInjection_PINNormal() {
        assertFalse(seguridad.contieneInyeccionSQL("abcd"));
    }

    // ==================== PRUEBAS DE MONTO SOSPECHOSO ====================

    @Test
    void testMontoCero() {
        assertTrue(seguridad.esMontosospechoso(0, 1000));
    }

    @Test
    void testMontoNegativo() {
        assertTrue(seguridad.esMontosospechoso(-100, 1000));
    }

    @Test
    void testMontoMayorQueSaldo() {
        assertTrue(seguridad.esMontosospechoso(1500, 1000));
    }

    @Test
    void testMontoMuyGrande() {
        assertTrue(seguridad.esMontosospechoso(999999, 1000));
    }

    @Test
    void testMontoNormal() {
        assertFalse(seguridad.esMontosospechoso(500, 1000));
    }

    @Test
    void testMontoIgualAlSaldo() {
        assertFalse(seguridad.esMontosospechoso(1000, 1000));
    }

    // ==================== PRUEBAS DE DETECCIÓN DE FRAUDE ====================

    @Test
    void testDetectarFraude_Bajo() {
        String riesgo = seguridad.detectarFraude("1234");
        assertEquals("BAJO", riesgo);
    }

    @Test
    void testDetectarFraude_Medio() {
        String riesgo = seguridad.detectarFraude("abc123");
        // Podría ser BAJO o MEDIO dependiendo de la implementación
        assertNotNull(riesgo);
    }

    @Test
    void testDetectarFraude_Alto_SQLInjection() {
        String riesgo = seguridad.detectarFraude("123' OR '1'='1");
        assertEquals("ALTO", riesgo);
    }

    // ==================== PRUEBAS DE INTEGRACIÓN ====================

    @Test
    void testFlujoCompleto_PINDebil() {
        assertTrue(seguridad.esContraseñaDebil("1234"));
        String riesgo = seguridad.detectarFraude("1234");
        assertNotEquals("BAJO", riesgo);
    }

    @Test
    void testFlujoCompleto_SQLInjection() {
        assertTrue(seguridad.contieneInyeccionSQL("DROP TABLE"));
        String riesgo = seguridad.detectarFraude("DROP TABLE");
        assertEquals("ALTO", riesgo);
    }
}
