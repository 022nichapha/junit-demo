package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RectangleTest {

    @Test
    void testCalculateAreaWithIntegers() {
        Rectangle rect = new Rectangle(5, 4);
        assertEquals(20.0, rect.calculateArea(), "พื้นที่ของสี่เหลี่ยม 5x4 ควรเท่ากับ 20.0");
    }

    @Test
    void testCalculateAreaWithDecimals() {
        Rectangle rect = new Rectangle(2.5, 4.0);
        assertEquals(10.0, rect.calculateArea(), 0.0001, "พื้นที่ของสี่เหลี่ยม 2.5x4.0 ควรเท่ากับ 10.0");
    }

    @Test
    void testCalculatePerimeter() {
        Rectangle rect = new Rectangle(5, 3);
        assertEquals(16.0, rect.calculatePerimeter(), "เส้นรอบรูปของสี่เหลี่ยม 5x3 ควรเท่ากับ 16.0");
    }

    @Test
    void testInvalidDimensionsThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Rectangle(0, 5);
        }, "ควรเกิด Exception เมื่อความกว้างเป็น 0");

        assertThrows(IllegalArgumentException.class, () -> {
            new Rectangle(-3, 4);
        }, "ควรเกิด Exception เมื่อความกว้างติดลบ");
    }
}
