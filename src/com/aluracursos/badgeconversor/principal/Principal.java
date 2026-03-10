package com.aluracursos.badgeconversor.principal;

import com.aluracursos.badgeconversor.calculos.ConsultaConversion;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ConsultaConversion consulta = new ConsultaConversion();
        int opcion = 0;

        while (opcion != 7) {
            System.out.println("\n*************************************************");
            System.out.println("BIENVENIDO A BADGE CONVERSOR");
            System.out.println("Elija una opcion:");
            System.out.println("1) Dólar Americano  a Peso Chileno");
            System.out.println("2) Peso Chileno     a Dólar Americano");
            System.out.println("3) Dólar Americano  a Peso Colombiano");
            System.out.println("4) Peso Colombiano  a Dólar Americano");
            System.out.println("5) Dólar Americano  a Sol Peruano");
            System.out.println("6) Sol Peruano      a Dólar Americano");
            System.out.println("7) Salir");
            System.out.println("*************************************************");

            try {
                opcion = teclado.nextInt();
            } catch (Exception e) {
                System.out.println("Por favor, ingrese un número válido del 1 al 7");
                teclado.nextLine();
                continue;
            }

            if (opcion == 7) {
                System.out.println("¡Gracias por usar Badge Conversor!");
                break;
            }

            String monedaBase = "";
            String monedaObjetivo = "";

            switch (opcion) {
                case 1:
                    monedaBase = "USD";
                    monedaObjetivo = "CLP";
                    break;
                case 2:
                    monedaBase = "CLP";
                    monedaObjetivo = "USD";
                    break;
                case 3:
                    monedaBase = "USD";
                    monedaObjetivo = "COP";
                    break;
                case 4:
                    monedaBase = "COP";
                    monedaObjetivo = "USD";
                    break;
                case 5:
                    monedaBase = "USD";
                    monedaObjetivo = "PEN";
                    break;
                case 6:
                    monedaBase = "PEN";
                    monedaObjetivo = "USD";
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
                    continue;
            }

            System.out.println("Ingrese el valor que deseas convertir:");
            double cantidad = teclado.nextDouble();

            try {
                double tasa = consulta.obtenerTasa(monedaBase, monedaObjetivo);

                double resultado = cantidad * tasa;

                System.out.printf("El valor de %.2f [%s] corresponde al valor final de ---> %.2f [%s]\n",
                        cantidad, monedaBase, resultado, monedaObjetivo);
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        }

        teclado.close();
    }
}