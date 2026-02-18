package pe.edu.ulima;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest {
    @Test
    public void testSayHello() {
        assertEquals("¡Hola Mundo DevOps!", App.sayHello());
    }
}
