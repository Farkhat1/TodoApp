package org.example;


import java.util.ArrayList;
import java.util.Scanner;

public class TodoApp {
    public static void main(String[] args) {
        ArrayList<String> todos = new ArrayList<>(); // Список дел
        Scanner scanner = new Scanner(System.in); // Ввод с клавиатуры

        while (true) {
            System.out.println("\n=== Список дел ===");
            for (int i = 0; i < todos.size(); i++) {
                System.out.println((i+1) + ". " + todos.get(i));
            }

            System.out.println("\nМеню:");
            System.out.println("1 - Добавить дело");
            System.out.println("2 - Удалить дело");
            System.out.println("3 - Выйти");

            System.out.println("Выберите действие: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Чистим буфер

            if (choice == 1) {
                System.out.println("Введите дело: ");
                String task = scanner.nextLine();
                todos.add(task);
                System.out.println("Дело добавлено!");
            }
            else if (choice == 2) {
                System.out.println("Введите номер дела, которое хотите удалить: ");
                int num = scanner.nextInt();
                if (num > 0 && num <= todos.size()) {
                    todos.remove(num-1);
                    System.out.println("Дело было удалено!");
                } else {
                    System.out.println("Неверный номер!");
                }
            }
            else if (choice == 3) {
                System.out.println("Выход...");
                break;
            }
            else {
                System.out.println("Неверная команда!");
            }
        }

        scanner.close();
    }
}