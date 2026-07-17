package com.mycompany.calculadoraavanzada;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculadoraAvanzadaTest {

    @Test
    public void deberiaResolverEcuacionConDosSoluciones() {
        CalculadoraAvanzada calculadora = new CalculadoraAvanzada();

        double[] resultado =
                calculadora.resolverEcuacionCuadratica(1, -3, 2);

        assertEquals(2.0, resultado[0], 0.0001);
        assertEquals(1.0, resultado[1], 0.0001);
    }

    @Test
    public void deberiaResolverEcuacionConSolucionesIguales() {
        CalculadoraAvanzada calculadora = new CalculadoraAvanzada();

        double[] resultado =
                calculadora.resolverEcuacionCuadratica(1, -2, 1);

        assertEquals(1.0, resultado[0], 0.0001);
        assertEquals(1.0, resultado[1], 0.0001);
    }

    @Test
    public void deberiaMostrarErrorCuandoANoEsValido() {
        CalculadoraAvanzada calculadora = new CalculadoraAvanzada();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.resolverEcuacionCuadratica(0, 3, 2)
        );
    }

    @Test
    public void deberiaMostrarErrorSiNoHaySolucionesReales() {
        CalculadoraAvanzada calculadora = new CalculadoraAvanzada();

        assertThrows(
                ArithmeticException.class,
                () -> calculadora.resolverEcuacionCuadratica(1, 2, 5)
        );
    }
}
