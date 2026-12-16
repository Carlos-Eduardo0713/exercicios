package application;

import util.ConversorMedidas;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a medida em pés: ");
        double feet = sc.nextDouble();

        System.out.print("Equivalente em polegadas: ");
        System.out.printf("%.2f", ConversorMedidas.pesParaPolegadas(feet));

        System.out.print("\nEquivalente em centímetros: ");
        System.out.printf("%.2f\n", ConversorMedidas.pesParaCentimetros(feet));

        System.out.println("\n[Info] Constantes do sistema:");
        System.out.printf("1 Pé = %.2f polegadas", ConversorMedidas.FEET);
        System.out.printf("\n1 Polegada = %.2f cm", ConversorMedidas.INCH);

        sc.close();
    }
}
