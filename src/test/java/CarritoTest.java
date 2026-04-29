import com.generation.Carrito;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class CarritoTest {

    @Test
    void elCarritoCreadoEstaVacio(){
        Carrito carrito = new Carrito();

        assertTrue(carrito.estaVacio());
    }
}
