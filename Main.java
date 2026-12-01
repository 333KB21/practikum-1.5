
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static String inputString() {
        while (true) {
            System.out.print("Введіть рядок (мінімум 2 слова, кожне від 3 символів): ");
            String text = scanner.nextLine().trim();
            String[] words = text.isEmpty() ? new String[0] : text.split("\\s+");

            boolean valid = words.length >= 2;

            for (String word : words) {
                if (word.length() < 3) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                return text;
            }

            System.out.println("Помилка! Введіть щонайменше 2 слова, кожне з яких має не менше 3 символів.");
        }
    }

    public static String reverseString(String text) {
        return new StringBuilder(text).reverse().toString();
    }

    public static String reverseWords(String text) {
        String[] words = text.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                result.append(" ");
            }

            result.append(new StringBuilder(words[i]).reverse());
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String text = inputString();

        while (true) {
            System.out.println("\nОберіть функцію:");
            System.out.println("1 - Перевернути весь рядок");
            System.out.println("2 - Перевернути кожне слово окремо");
            System.out.println("0 - Вихід");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("Результат: " + reverseString(text));
                    break;
                case "2":
                    System.out.println("Результат: " + reverseWords(text));
                    break;
                case "0":
                    System.out.println("Програму завершено.");
                    return;
                default:
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
    }
}
