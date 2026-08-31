package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ange ditt namn: ");
        String namn = scanner.nextLine();

        System.out.print("Ange din vikt (kg): ");
        double vikt = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Ange din längd (cm): ");
        double langdCm = scanner.nextDouble();
        scanner.nextLine();

        double langdMeter = langdCm / 100.0;
        double bmi = vikt / (langdMeter * langdMeter);

        System.out.printf("Hej %s, ditt BMI är %.1f%n", namn, bmi);

        scanner.close();
    }
}