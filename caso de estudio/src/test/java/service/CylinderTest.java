package service;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CylinderTest {
    private Cylinder cy;

    @Before
    public void setUp() {
        cy = new Cylinder(10, 5, 0, 0);
    }

    @Test
    public void testGetName() {
        assertEquals("cilindro", cy.getName());
    }

    @Test
    public void testGetHeight() {
        assertEquals(10.0, cy.getHeight(), 0.001);
    }

    @Test
    public void testArea() {
        double expected = 2 * 3.14159 * 5 * (5 + 10);
        assertEquals(expected, cy.area(), 0.001);
    }

    @Test
    public void testVolume() {
        double expected = (3.14159 * 5 * 5) * 10;
        assertEquals(expected, cy.volume(), 0.001);
    }

    @Test
    public void testToString() {
        assertTrue(cy.toString().contains("Altura = 10.0"));
    }
}
