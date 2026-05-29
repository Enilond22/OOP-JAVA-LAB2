package ua.edu.sumdu.j2se.pr2.game;

import java.util.Random;
import java.util.Scanner;

public class DiceGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Практична робота №2");
        System.out.println("Виконав: Кучерявенко Роман, група ІН-33-4");
        System.out.println("Гра в кубики");

        int rolls;
        while (true) {
            System.out.print("Введіть кількість кидків (від 1 до 10): ");
            if (scanner.hasNextInt()) {
                rolls = scanner.nextInt();
                if (rolls >= 1 && rolls <= 10) {
                    break;
                }
            } else {
                scanner.next();
            }
            System.out.println("Помилка: введіть число від 1 до 10.");
        }

        int[] counts = new int[6];
        int min = 6;
        int max = 1;

        System.out.println("Результати кидків:");
        for (int i = 0; i < rolls; i++) {
            int value = random.nextInt(6) + 1;
            counts[value - 1]++;

            if (value < min) {
                min = value;
            }
            if (value > max) {
                max = value;
            }

            System.out.println("Кидок " + (i + 1) + ": " + value);
        }

        System.out.println("Підсумок:");
        for (int i = 0; i < counts.length; i++) {
            System.out.println("Число " + (i + 1) + " випало " + counts[i] + " раз(и)");
        }
        System.out.println("Найбільше значення: " + max);
        System.out.println("Найменше значення: " + min);

        scanner.close();
    }
}
