package ru.example.food;

/** Фрукт. */
public class Fruit extends Food {
    /**
     * @param name      название фрукта
     * @param edible    съедобен ли
     * @param nutrition пищевая ценность
     */
    public Fruit(String name, boolean edible, Nutrition nutrition) {
        super(name, edible, nutrition);
    }
}