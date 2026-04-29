import com.generation.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    @Test
    void CrearProductoDeManeraCorrecta(){
        Producto producto = new Producto("Arroz",2500.0,5);

        assertEquals("Arroz", producto.getNombre());
        assertEquals(2500.0,producto.getPrecio());
        assertEquals(5,producto.getStock());
    }

    @Test
    void lanzarErrorDePrecioNegativo(){
        assertThrows(IllegalArgumentException.class, () -> {
            new Producto("Arroz",-2500.0,5);
        });
    }

    @Test
    void lanzarErorDeStockNegativo(){
        assertThrows(IllegalArgumentException.class, () -> {
            new Producto("Arroz",2500.0,-5);
        });
    }

    @Test
    void validarProductoConStockPositivo(){
        Producto producto = new Producto("Arroz",2500.0,5);
        assertTrue(producto.estaDisponible());
    }

    @Test
    void validarProductoConStockEnCero(){
        Producto producto = new Producto("Arroz",2500.0,0);
        assertFalse(producto.estaDisponible());
    }

}
