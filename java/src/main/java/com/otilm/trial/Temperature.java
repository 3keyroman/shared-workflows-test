package com.otilm.trial;

/** A temperature in degrees Celsius. */
public record Temperature(double celsius) {

    public double fahrenheit() {
        return celsius * 9 / 5 + 32;
    }

    public boolean isFreezing() {
        return celsius <= 0;
    }
}
