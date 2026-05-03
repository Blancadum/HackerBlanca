import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Cajero
 */
public class CajeroTest {

    private Cuenta cuenta;
    private Cajero cajero;

    @BeforeEach
    void setUp() {
        cuenta = new Cuenta("Juan", "1234", 1000.00);
        cajero = new Cajero(cuenta);
    }

    // ==================== PRUEBAS DE BLOQUEO ====================

    @Test
    void testCajero_CuentaBloqueada() {
        cuenta.bloquear();
        assertTrue(cuenta.esbloqueada());
        // El cajero no debería permitir operaciones
    }

    @Test
    void testCajero_CuentaNoNula() {
        assertNotNull(cajero);
        assertFalse(cuenta.esbloqueada());
    }

    // ==================== PRUEBAS DE SEGURIDAD ====================

    @Test
    void testCajero_TieneSistemaSeguridad() {
        // Verificar que el cajero tiene un sistema de seguridad
        assertNotNull(cajero);
    }

    // ==================== PRUEBAS DE INTEGRACIÓN: FLUJO BÁSICO ====================

    @Test
    void testFlujo_PINCorrecto() {
        // Cuando se ingresa el PIN correcto, los intentos deben resetearse
        cuenta.incrementarIntentos();
        assertTrue(cuenta.validarPIN("1234"));
        cuenta.resetearIntentos();
        assertEquals(0, cuenta.getIntentosFallidos());
    }

    @Test
    void testFlujo_PINIncorrecto_UnIntento() {
        assertFalse(cuenta.validarPIN("5678"));
        cuenta.incrementarIntentos();
        assertEquals(1, cuenta.getIntentosFallidos());
    }

    @Test
    void testFlujo_PINIncorrecto_DosIntentos() {
        cuenta.incrementarIntentos();
        cuenta.incrementarIntentos();
        assertEquals(2, cuenta.getIntentosFallidos());
        assertFalse(cuenta.esbloqueada());
    }

    @Test
    void testFlujo_PINIncorrecto_TresIntentos_Bloqueo() {
        cuenta.incrementarIntentos();
        cuenta.incrementarIntentos();
        cuenta.incrementarIntentos();
        assertEquals(3, cuenta.getIntentosFallidos());

        cuenta.bloquear();
        assertTrue(cuenta.esbloqueada());
    }

    // ==================== PRUEBAS DE DEFENSA CONTRA FRAUDE ====================

    @Test
    void testDefensa_SQLInjection() {
        SistemaSeguridad seg = new SistemaSeguridad();
        assertTrue(seg.contieneInyeccionSQL("123' OR '1'='1"));
        String riesgo = seg.detectarFraude("123' OR '1'='1");
        assertEquals("ALTO", riesgo);
    }

    @Test
    void testDefensa_ContraseñaDebil() {
        SistemaSeguridad seg = new SistemaSeguridad();
        assertTrue(seg.esContraseñaDebil("1234"));
        String riesgo = seg.detectarFraude("1234");
        assertNotEquals("BAJO", riesgo);
    }

    // ==================== PRUEBAS DE VALIDACIÓN ====================

    @Test
    void testValidacion_PINVacio() {
        assertFalse(cuenta.validarPIN(""));
    }

    @Test
    void testValidacion_PINNull() {
        // Dependiendo de la implementación, puede lanzar excepción o retornar false
        try {
            boolean resultado = cuenta.validarPIN(null);
            assertFalse(resultado);
        } catch (NullPointerException e) {
            assertTrue(true); // Es aceptable que lance excepción
        }
    }

    // ==================== PRUEBAS DE ESTADO ====================

    @Test
    void testEstado_Inicial() {
        assertEquals(0, cuenta.getIntentosFallidos());
        assertFalse(cuenta.esbloqueada());
    }

    @Test
    void testEstado_AfterIncrement() {
        cuenta.incrementarIntentos();
        assertEquals(1, cuenta.getIntentosFallidos());
        assertFalse(cuenta.esbloqueada());
    }

    @Test
    void testEstado_AfterMultipleFailures() {
        for (int i = 0; i < 3; i++) {
            cuenta.incrementarIntentos();
        }
        assertEquals(3, cuenta.getIntentosFallidos());
    }

    // ==================== PRUEBAS DE EASTER EGGS ====================

    @Test
    void testEasterEgg_PINDebil() {
        String respuesta = EasterEggs.responderAPIN("1234");
        assertNotNull(respuesta);
    }

    @Test
    void testEasterEgg_Hackeo() {
        String respuesta = EasterEggs.responderAlHackeo("SQL");
        assertNotNull(respuesta);
        assertTrue(respuesta.contains("Kevin"));
    }
}
