package com.example.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void testHelloMessage() {
        String message = "Hello, Java 21 with Maven!";
        assertEquals("Hello, Java 21 with Maven!", message);
    }
}

