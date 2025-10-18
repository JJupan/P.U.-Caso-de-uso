package service;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CircleTest {
    private Circle c;

    @Before
    public void setUp() {
        c = new Circle(5, 2, 3);
    }

    @Test
    public void testGetName() {
        assertEquals("círculo", c.getName());
    }

    @Test
    public void testGetRadius() {
        assertEquals(5.0, c.getRadius(), 0.001);
    }

    @Test
    public void testArea() {
        double expected = 3.14159 * 5 * 5;
        assertEquals(expected, c.area(), 0.001);
    }

    @Test
    public void testToString() {
        assertTrue(c.toString().contains("Centro = [2.0, 3.0]"));
        assertTrue(c.toString().contains("Radio = 5.0"));
    }
}
