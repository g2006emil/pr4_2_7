package ru;

import java.util.Scanner;

public class ThrowsDemo {

    public void getKey() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите ключ: ");

        String key = scanner.nextLine();

        try {

            printDetails(key);

        } catch (Exception e) {

            System.out.println(
                    "Ошибка: " + e.getMessage()
            );
        }
    }

    public void printDetails(String key) throws Exception {

        try {

            String message = getDetails(key);

            System.out.println(message);

        } catch (Exception e) {

            throw e;
        }
    }

    private String getDetails(String key) throws Exception {

        if (key.isEmpty()) {

            throw new Exception(
                    "Key set to empty string"
            );
        }

        return "data for " + key;
    }
}
