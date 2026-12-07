import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SpotTest {

    @Test
    void compareToEqual() {
        assertEquals(0, new Spot("a", 0, 10).compareTo(new Spot("b", 0, 20)));
    }

    @Test
    void compareToGreater() {
        assertEquals(1, new Spot("a", 10, 20).compareTo(new Spot("b", 0, 10)));
    }

    @Test
    void compareToLess() {
        assertEquals(-1, new Spot("a", 0, 10).compareTo(new Spot("b", 5, 10)));
    }

    @Test
    void randomSpotName() {
        assertEquals(4, Spot.randomSpot().name().length());
    }

    @Test
    void randomSpotCoordinates() {
        for (int i = 0; i < 10; i++) {
            Spot s = Spot.randomSpot();
            assertTrue(s.longitude() >= -180 && s.longitude() <= 180);
            assertTrue(s.latitude() >= -90 && s.latitude() <= 90);
        }
    }
}
