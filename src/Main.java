import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("1. Введіть ціле число: ");
        int number = scanner.nextInt();
        clearScanner(scanner);
        System.out.println("Квадрат числа " + number + " дорівнює " + squareOfNumber(number) + ".");

        double radius = 3.5;
        double height = 10.0;
        System.out.println("2. Об'єм циліндра з радіусом " + radius + " і висотою + " + height + " дорівнює " + cylinderVolume(radius, height));

        int[] array = {10, 20, 30, 40, 50};
        System.out.println("3. Масив чисел:" + Arrays.toString(array));
        System.out.println("Сума всіх елементів масиву дорівнює " + sumArray(array));

        System.out.print("4. Введіть рядок: ");
        String text = scanner.nextLine();
        System.out.println("Рядок в зворотньому порядку: " + reverseString(text));

        System.out.print("5. Введіть a: ");
        int a = scanner.nextInt();
        System.out.print("Введіть b: ");
        int b = scanner.nextInt();
        System.out.println("Результат " + a + "^" + b + " дорівнює " + powOfNumber(a, b) + ".");

        System.out.print("6. Введіть ціле число n: ");
        int n = scanner.nextInt();
        System.out.print("Введіть текстовий рядок: ");
        clearScanner(scanner);
        String line = scanner.nextLine();
        System.out.println(buildRepeatedText(n, line));
    }

    public static int squareOfNumber(int number) {
        return number * number;
    }

    public static double cylinderVolume(double radius, double height) {
        return Math.PI * radius * radius * height;
    }

    public static int sumArray(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }

    public static String reverseString(String text) {
        return new StringBuilder(text).reverse().toString();
    }

    public static double powOfNumber(int number, int pow) {
        return Math.pow(number, pow);
    }

    public static String buildRepeatedText(int n, String text) {
        return new StringBuilder().repeat(text + "\n", n).toString().trim();
    }

    public static void clearScanner(Scanner scanner) {
        scanner.nextLine();
    }
}