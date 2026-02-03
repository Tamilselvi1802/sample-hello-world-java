import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SampleHelloWorldTest {

    @Test
    void testMessage() {
        assertEquals("Hello World", HelloWorld.getMessage());
    }
}
