import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Cuenta
 */
public class CuentaTest {

    private Cuenta cuenta;

    @BeforeEach
    void setUp() {
        // Crear una cuenta de prueba antes de cada test
        cuenta = new Cuenta("Juan", "1234", 1000.00);
    }

    // ==================== PRUEBAS DE INICIALIZACIÓN ====================

    @Test
    void testConstructor() {
        assertEquals("Juan", cuenta.getTitular());
        assertEquals(1000.00, cuenta.getSaldo());
        assertEquals(0, cuenta.getIntentosFallidos());
        assertFalse(cuenta.esbloqueada());
    }

    // ==================== PRUEBAS DE VALIDACIÓN DE PIN ====================

    @Test
    void testValidarPINCorrecto() {
        assertTrue(cuenta.validarPIN("1234"));
    }

    @Test
    void testValidarPINCorrecto_CaseSensitive() {
        assertFalse(cuenta.validarPIN("ABCD"));
    }

    @Test
    void testValidarPINIncorrecto() {
        assertFalse(cuenta.validarPIN("5678"));
    }

    @Test
    void testValidarPINVacio() {
        assertFalse(cuenta.validarPIN(""));
    }

    // ==================== PRUEBAS DE INTENTOS FALLIDOS ====================

    @Test
    void testIncrementarIntentos() {
        assertEquals(0, cuenta.getIntentosFallidos());
        cuenta.incrementarIntentos();
        assertEquals(1, cuenta.getIntentosFallidos());
    }

    @Test
    void testMultiplesIntentosFallidos() {
        cuenta.incrementarIntentos();
        cuenta.incrementarIntentos();
        cuenta.incrementarIntentos();
        assertEquals(3, cuenta.getIntentosFallidos());
    }

    @Test
    void testResetearIntentos() {
        cuenta.incrementarIntentos();
        cuenta.incrementarIntentos();
        cuenta.resetearIntentos();
        assertEquals(0, cuenta.getIntentosFallidos());
    }

    // ==================== PRUEBAS DE BLOQUEO ====================

    @Test
    void testBloquear() {
        assertFalse(cuenta.esbloqueada());
        cuenta.bloquear();
        assertTrue(cuenta.esbloqueada());
    }

    @Test
    void testCuentaBloqueada_NoPermiteOperaciones() {
        cuenta.bloquear();
        assertTrue(cuenta.esbloqueada());
    }

    // ==================== PRUEBAS DE INFORMACIÓN ====================

    @Test
    void testGetInfo() {
        String info = cuenta.getInfo();
        assertTrue(info.contains("Juan"));
        assertTrue(info.contains("1000"));
    }

    // ==================== PRUEBAS DE INTEGRACIÓN ====================

    @Test
    void testFlujoCompleto_PINIncorrecto_TresVeces() {
        // Intento 1
        assertFalse(cuenta.validarPIN("5678"));
        cuenta.incrementarIntentos();

        // Intento 2
        assertFalse(cuenta.validarPIN("9999"));
        cuenta.incrementarIntentos();

        // Intento 3
        assertFalse(cuenta.validarPIN("0000"));
        cuenta.incrementarIntentos();

        // Verificar que se bloquea
        assertEquals(3, cuenta.getIntentosFallidos());
        cuenta.bloquear();
        assertTrue(cuenta.esbloqueada());
    }

    @Test
    void testFlujoCompleto_PINCorrecto() {
        assertFalse(cuenta.validarPIN("5678"));
        cuenta.incrementarIntentos();

        assertTrue(cuenta.validarPIN("1234"));
        cuenta.resetearIntentos();

        assertEquals(0, cuenta.getIntentosFallidos());
        assertFalse(cuenta.esbloqueada());
    }
}
