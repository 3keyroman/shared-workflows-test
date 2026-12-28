package com.otilm.trial;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemperatureTest {

    @Test
    void convertsToFahrenheit() {
        assertEquals(212, new Temperature(100).fahrenheit(), 0.001);
    }

    @Test
    void freezesAtZero() {
        assertTrue(new Temperature(0).isFreezing());
        assertFalse(new Temperature(1).isFreezing());
    }
}
