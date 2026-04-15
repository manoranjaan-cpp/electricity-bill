package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {

    @Test
    public void testLowUsage() {
        // 100 units → 100 * 2 = 200
        assertEquals(200, App.calculateBill(100), 0);
    }

    @Test
    public void testMediumUsage() {
        // 150 units → (100*2) + (50*3) = 200 + 150 = 350
        assertEquals(350, App.calculateBill(150), 0);
    }

    @Test
    public void testHighUsage() {
        // 250 units → (100*2) + (100*3) + (50*5) = 200 + 300 + 250 = 750
        assertEquals(750, App.calculateBill(250), 0);
    }
}