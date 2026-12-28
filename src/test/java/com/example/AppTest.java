
package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    App obj = new App();

    @Test
    public void testAddition() {
        assertEquals(30, obj.add(10, 20));
    }

    @Test
    public void testAdditionWithZero() {
        assertEquals(10, obj.add(10, 0));
    }

    @Test
    public void testAdditionWithNegativeNumbers() {
        assertEquals(-10, obj.add(-5, -5));
    }
}
