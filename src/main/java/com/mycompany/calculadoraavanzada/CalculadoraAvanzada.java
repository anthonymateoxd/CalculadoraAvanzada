package com.mycompany.calculadoraavanzada;

public class CalculadoraAvanzada {

    private static final double EPSILON = 1e-12;

    public double[] resolverEcuacionCuadratica(double a, double b, double c) {

        if (Math.abs(a) < EPSILON) {
            throw new IllegalArgumentException(
                    "El coeficiente 'a' no puede ser cero."
            );
        }

        double discriminante = (b * b) - (4 * a * c);

        if (discriminante < 0) {
            throw new ArithmeticException(
                    "La ecuación no tiene soluciones reales."
            );
        }

        double raizDiscriminante = Math.sqrt(discriminante);

        double x1 = (-b + raizDiscriminante) / (2 * a);
        double x2 = (-b - raizDiscriminante) / (2 * a);

        return new double[]{x1, x2};
    }
}
