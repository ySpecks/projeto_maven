package com.demo;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CalculadoraTestFalha {

    private Calculadora calc = new Calculadora();

    @Test
    public void divisaoPorZeroDeveFalhar() {
        // ASSERT 2/0 == 0 (FALHA ESPERADA)
        assertEquals(0, calc.dividir(2, 0));
    }
}
