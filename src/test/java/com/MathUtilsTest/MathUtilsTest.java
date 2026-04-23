package com.MathUtilsTest;

// 1. Import class MathUtils từ package bên main
import com.MathUtils.MathUtils;

// 2. Import thư viện của JUnit 5 (jupiter) thay vì JUnit 4
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MathUtilsTest {

    @Test
    public void testAdd() {
        MathUtils mathUtils = new MathUtils();
        int expected = 999;
        int actual = mathUtils.add(2, 3);

        assertEquals(expected, actual);
    }

    @Test
    void testFileCreation() {
        MathUtils math = new MathUtils();
        // Test này sẽ báo lỗi (Failed) trên Ubuntu và MacOS trong GitHub Actions
        assertDoesNotThrow(() -> math.createTempFile());
    }
}