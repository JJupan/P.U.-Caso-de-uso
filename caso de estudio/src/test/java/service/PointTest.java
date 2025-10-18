package service;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class PointTest {
    private Point p;

    @Before
    public void setUp() {
        p = new Point(2, 3);
    }

    @Test
    public void testGetName() {
        assertEquals("punto", p.getName());
    }

    @Test
    public void testGetCoordinates() {
        assertEquals(2.0, p.getX(), 0.001);
        assertEquals(3.0, p.getY(), 0.001);
    }

    @Test
    public void testToString() {
        assertEquals("[2.0, 3.0]", p.toString());
    }

    @Test
    public void testAreaAndVolume() {
        assertEquals(0.0, p.area(), 0.001);
        assertEquals(0.0, p.volume(), 0.001);
    }
}
