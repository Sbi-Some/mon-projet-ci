package com.formation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CalculatriceTest {

    private final Calculatrice calc = new Calculatrice();

    @Test
    void additionDeuxNombres() {
        assertEquals(5, calc.additionner(2, 3));
    }

    @Test
    void multiplicationDeuxNombres() {
        assertEquals(12, calc.multiplier(3, 4));
    }
}