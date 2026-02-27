

import java.util.InputMismatchException;
import java.util.Scanner;

public class AuthSystem {

    private static final Scanner scanner = new Scanner(System.in);
    private static final String[][] users = new String[15][2];
    private static int count = 0;

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int option = getMenuChoice();

            switch (option) {
                case 1 -> addUser();
                case 2 -> removeUser();
                case 3 -> showUsers();
                case 4 -> {
                    System.out.println("Програма завершена.");
                    return;
                }
                default -> System.out.println("Невірний пункт меню!");
            }
        }
    }

    private static void showMenu() {
        System.out.println("=== Головне меню ===");
        System.out.println("1. Додати користувача");
        System.out.println("2. Видалити користувача");
        System.out.println("3. Переглянути користувачів");
        System.out.println("4. Вихід");
    }

    private static int getMenuChoice() {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine();
            return choice;
        } catch (InputMismatchException e) {
            System.out.println("Потрібно ввести число!");
            scanner.nextLine();
            return -1;
        }
    }

    private static void addUser() {
        if (count >= users.length) {
            System.out.println("Досягнуто максимум користувачів (15).");
            return;
        }

        String[] newUser = readUserData();
        users[count++] = newUser;
        System.out.println("Користувача успішно додано!\n");
    }

    private static String[] readUserData() {
        while (true) {
            System.out.print("Введіть ім'я: ");
            String username = scanner.nextLine();

            System.out.print("Введіть пароль: ");
            String password = scanner.nextLine();

            try {
                validate(username, password);
                return new String[]{username, password};
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static void validate(String username, String password) {

        if (username.length() < 5 || username.contains(" ")) {
            throw new IllegalArgumentException("Ім'я мінімум 5 символів без пробілів.");
        }

        String[] forbidden = {"admin", "pass", "password", "qwerty"};
        for (String word : forbidden) {
            if (password.toLowerCase().contains(word)) {
                throw new IllegalArgumentException("Пароль містить заборонене слово.");
            }
        }

        if (password.length() < 10) {
            throw new IllegalArgumentException("Пароль мінімум 10 символів.");
        }

        if (!password.matches("^[a-zA-Z0-9\\p{Punct}]+$")) {
            throw new IllegalArgumentException("Пароль містить недопустимі символи.");
        }

        int digits = 0;
        int specials = 0;

        for (char ch : password.toCharArray()) {
            if (Character.isDigit(ch)) digits++;
            else if (!Character.isLetter(ch)) specials++;
        }

        if (digits < 3) {
            throw new IllegalArgumentException("Мінімум 3 цифри.");
        }

        if (specials < 1) {
            throw new IllegalArgumentException("Мінімум 1 спецсимвол.");
        }
    }

    private static void removeUser() {
        if (count == 0) {
            System.out.println("Список порожній.");
            return;
        }

        showUsers();

        System.out.print("Введіть номер користувача: ");
        try {
            int index = scanner.nextInt() - 1;
            scanner.nextLine();

            if (index < 0 || index >= count) {
                System.out.println("Такого користувача не існує.");
                return;
            }

            for (int i = index; i < count - 1; i++) {
                users[i] = users[i + 1];
            }

            users[--count] = null;
            System.out.println("Користувача видалено.\n");

        } catch (InputMismatchException e) {
            System.out.println("Потрібно ввести число.");
            scanner.nextLine();
        }
    }

    private static void showUsers() {
        System.out.println("--- Список користувачів ---");

        if (count == 0) {
            System.out.println("Користувачів немає.");
        } else {
            for (int i = 0; i < count; i++) {
                System.out.println((i + 1) + ". " + users[i][0]);
            }
        }
        System.out.println();
    }
}