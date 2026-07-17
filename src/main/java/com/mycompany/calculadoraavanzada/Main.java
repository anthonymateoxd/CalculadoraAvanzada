package com.mycompany.calculadoraavanzada;

public class Main {

    public static void main(String[] args) {

        CalculadoraAvanzada calculadora = new CalculadoraAvanzada();

        ejecutarCaso(calculadora, 1, -3, 2,
                "Caso 1: dos soluciones diferentes");

        ejecutarCaso(calculadora, 1, -2, 1,
                "Caso 2: dos soluciones iguales");

        ejecutarCaso(calculadora, 0, 3, 2,
                "Caso 3: coeficiente a igual a cero");

        ejecutarCaso(calculadora, 1, 2, 5,
                "Caso 4: sin soluciones reales");
    }

    private static void ejecutarCaso(
            CalculadoraAvanzada calculadora,
            double a,
            double b,
            double c,
            String descripcion
    ) {
        System.out.println("--------------------------------");
        System.out.println(descripcion);
        System.out.println(
                "Ecuación: " + a + "x² + " + b + "x + " + c + " = 0"
        );

        try {
            double[] resultados =
                    calculadora.resolverEcuacionCuadratica(a, b, c);

            System.out.println("x1 = " + resultados[0]);
            System.out.println("x2 = " + resultados[1]);

        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
