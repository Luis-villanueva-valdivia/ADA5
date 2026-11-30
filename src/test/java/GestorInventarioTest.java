import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GestorInventarioTest {

    private GestorInventario gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorInventario();
    }

    @Test
    void calcularPrecioFinal_limitesDeDescuento() {
        // Arrange
        double precioBase = 200.0;

        // Act
        double sinDescuento = gestor.calcularPrecioFinal(precioBase, 0.0, false);

        // Assert
        assertEquals(200.0, sinDescuento, 0.0001);
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(precioBase, -10.0, false));
    }

    @Test
    void hayStockSuficiente_limitesDeStock() {
        // Arrange
        int stock = 10;

        // Act
        boolean stockExacto = gestor.hayStockSuficiente(stock, 10);
        boolean stockInsuficiente = gestor.hayStockSuficiente(stock, 15);

        // Assert
        assertTrue(stockExacto);
        assertFalse(stockInsuficiente);
    }

    @Test
    void generarCodigoLote_categoriaNula_devuelveNull() {
        // Arrange
        String categoria = null;

        // Act
        String codigo = gestor.generarCodigoLote(categoria, 1);

        // Assert
        assertNull(codigo);
    }

    @Test
    void generarCodigoLote_numeroCero_lanzaExcepcion() {
        // Arrange
        int numeroInvalido = 0;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("BEBIDAS", numeroInvalido));
    }
}
