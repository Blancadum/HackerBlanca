import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase EasterEggs
 */
public class EasterEggsTest {

    // ==================== PRUEBAS DE RESPUESTA A PIN ====================

    @Test
    void testResponderAPIN_1234() {
        String respuesta = EasterEggs.responderAPIN("1234");
        assertNotNull(respuesta);
        assertTrue(respuesta.contains("mitad del planeta"));
    }

    @Test
    void testResponderAPIN_0000() {
        String respuesta = EasterEggs.responderAPIN("0000");
        assertNotNull(respuesta);
        assertTrue(respuesta.contains("CLARO"));
    }

    @Test
    void testResponderAPIN_Contraseña() {
        String respuesta = EasterEggs.responderAPIN("contraseña");
        assertNotNull(respuesta);
        assertTrue(respuesta.contains("CONTRASEÑA"));
    }

    @Test
    void testResponderAPIN_PINNormal() {
        String respuesta = EasterEggs.responderAPIN("abcd");
        assertNull(respuesta);
    }

    // ==================== PRUEBAS DE RESPUESTA A MONTO ====================

    @Test
    void testResponderAMonto_Cero() {
        String respuesta = EasterEggs.responderAMonto(0, 1000);
        assertNotNull(respuesta);
        assertTrue(respuesta.contains("aire"));
    }

    @Test
    void testResponderAMonto_MayorQueSaldo() {
        String respuesta = EasterEggs.responderAMonto(2000, 1000);
        assertNotNull(respuesta);
        assertTrue(respuesta.contains("dinero") || respuesta.contains("suficiente"));
    }

    @Test
    void testResponderAMonto_MuyGrande() {
        String respuesta = EasterEggs.responderAMonto(999999, 1000);
        assertNotNull(respuesta);
        assertTrue(respuesta.contains("riñón") || respuesta.contains("vender"));
    }

    @Test
    void testResponderAMonto_Normal() {
        String respuesta = EasterEggs.responderAMonto(500, 1000);
        assertNull(respuesta);
    }

    // ==================== PRUEBAS DE RESPUESTA A HACKEO ====================

    @Test
    void testResponderAlHackeo_SQL() {
        String respuesta = EasterEggs.responderAlHackeo("SQL");
        assertNotNull(respuesta);
        assertTrue(respuesta.contains("Kevin Mitnick"));
    }

    @Test
    void testResponderAlHackeo_ContraseñaDebil() {
        String respuesta = EasterEggs.responderAlHackeo("CONTRASEÑA_DEBIL");
        assertNotNull(respuesta);
        assertTrue(respuesta.contains("débil"));
    }

    @Test
    void testResponderAlHackeo_Generico() {
        String respuesta = EasterEggs.responderAlHackeo("OTRO");
        assertNotNull(respuesta);
        assertTrue(respuesta.contains("HACKEO"));
    }

    // ==================== PRUEBAS DE EMOJIS Y FORMATO ====================

    @Test
    void testRespondeConEmojis_PIN() {
        String respuesta = EasterEggs.responderAPIN("1234");
        assertNotNull(respuesta);
        assertTrue(respuesta.contains("🎩") || respuesta.contains("🔓"));
    }

    @Test
    void testRespondeConEmojis_Monto() {
        String respuesta = EasterEggs.responderAMonto(0, 1000);
        assertNotNull(respuesta);
        assertTrue(respuesta.matches(".*[🎩💸💧🚨].*"));
    }

    // ==================== PRUEBAS DE NO NULIDAD ====================

    @Test
    void testResponderAPIN_NuncaNuloParaDatos() {
        String r1 = EasterEggs.responderAPIN("1234");
        String r2 = EasterEggs.responderAPIN("0000");
        String r3 = EasterEggs.responderAPIN("contraseña");

        assertNotNull(r1);
        assertNotNull(r2);
        assertNotNull(r3);
    }

    // ==================== PRUEBAS DE MENSAJES DISTINTOS ====================

    @Test
    void testMensajesDiferentes() {
        String r1 = EasterEggs.responderAPIN("1234");
        String r2 = EasterEggs.responderAPIN("0000");

        assertNotEquals(r1, r2);
    }
}
