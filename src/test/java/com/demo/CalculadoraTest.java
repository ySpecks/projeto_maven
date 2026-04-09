package com.demo;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CalculadoraTest {
    
    private Calculadora calc = new Calculadora();

    @Test
    public void somarPositivos() {
        assertEquals(5, calc.somar(2, 3));
    }

    @Test
    public void somarNegativos() {
        assertEquals(-5, calc.somar(-2, -3));
    }

    @Test
    public void somarZero() {
        assertEquals(2, calc.somar(2, 0));
    }

    @Test
    public void dividirNormal() {
        assertEquals(2, calc.dividir(6, 3));
    }

    @Test
    public void dividirPorUm() {
        assertEquals(5, calc.dividir(5, 1));
    }
}
