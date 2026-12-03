package ru.example.demo;

import ru.example.food.Food;
import ru.example.food.Fruit;
import ru.example.food.Vegetable;
import ru.example.food.Meat;
import ru.example.food.Nutrition;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {

    /**
     * Точка входа в программу.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {

        // --- Пункт 4: не менее 10 объектов ---
        List<Food> foods = new ArrayList<>();

        // Фрукты
        foods.add(new Fruit("Яблоко",       true,  new Nutrition(0.4, 0.4, 9.8)));
        foods.add(new Fruit("Банан",        true,  new Nutrition(1.5, 0.2, 21.8)));
        foods.add(new Fruit("Арбуз",        true,  new Nutrition(0.6, 0.1, 5.8)));
        foods.add(new Fruit("Лимон",        true,  new Nutrition(1.1, 0.3, 3.0)));
        foods.add(new Fruit("Волчья ягода", false, new Nutrition(0.5, 0.3, 7.0)));

        // Овощи
        foods.add(new Vegetable("Картофель", true, new Nutrition(2.0, 0.1, 17.0)));
        foods.add(new Vegetable("Морковь",   true, new Nutrition(0.9, 0.2, 9.6)));
        foods.add(new Vegetable("Огурец",    true, new Nutrition(0.8, 0.1, 3.8)));
        foods.add(new Vegetable("Перец",     true, new Nutrition(1.3, 0.1, 6.0)));

        // Мясо
        foods.add(new Meat("Говядина", true, new Nutrition(26.0, 16.0, 0.0)));
        foods.add(new Meat("Курица",   true, new Nutrition(25.0, 7.0,  0.0)));
        foods.add(new Meat("Свинина",  true, new Nutrition(20.0, 30.0, 0.0)));

        Scanner sc = new Scanner(System.in);

        // --- Пункт 5: съедобные фрукты с калорийностью меньше заданного числа ---
        System.out.print("Введите порог калорийности (ккал/100г): ");
        double maxCalories = sc.nextDouble();
        sc.nextLine(); // съесть перевод строки

        System.out.println();
        System.out.println("=== Съедобные фрукты с калорийностью < " + maxCalories + " ккал ===");
        boolean foundFruit = false;
        for (Food f : foods) {
            if (f instanceof Fruit && f.isEdible()
                    && f.getEnergyValue() < maxCalories) {
                System.out.println(f);
                foundFruit = true;
            }
        }
        if (!foundFruit) {
            System.out.println("(подходящих фруктов нет)");
        }

        // --- Пункт 6: еда, название которой заканчивается на заданную букву ---
        System.out.println();
        System.out.print("Введите букву, на которую должно заканчиваться название: ");
        String letter = sc.nextLine().trim().toLowerCase();

        System.out.println();
        System.out.println("=== Продукты, название которых оканчивается на '" + letter + "' ===");
        boolean foundByLetter = false;
        for (Food f : foods) {
            if (f.getName().toLowerCase().endsWith(letter)) {
                System.out.println(f);
                foundByLetter = true;
            }
        }
        if (!foundByLetter) {
            System.out.println("(таких продуктов нет)");
        }

        // --- Дополнительно: вывод всех объектов ---
        System.out.println();
        System.out.println("=== Все продукты ===");
        for (Food f : foods) {
            System.out.println(f);
        }

        sc.close();
    }
}

//