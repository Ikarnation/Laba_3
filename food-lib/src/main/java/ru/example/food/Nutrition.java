package ru.example.food;

/**
 * Пищевая ценность продукта (на 100 г).
 * Содержит белки, жиры и углеводы.
 */
public class Nutrition {

    private final double proteins;
    private final double fats;
    private final double carbohydrates;

    /**
     * @param proteins      белки, г
     * @param fats          жиры, г
     * @param carbohydrates углеводы, г
     */
    public Nutrition(double proteins, double fats, double carbohydrates) {
        this.proteins = proteins;
        this.fats = fats;
        this.carbohydrates = carbohydrates;
    }

    public double getProteins()      { return proteins; }
    public double getFats()          { return fats; }
    public double getCarbohydrates() { return carbohydrates; }

    /**
     * Энергетическая ценность на 100 г продукта.
     * Формула: 4*Б + 9*Ж + 4*У (ккал).
     *
     * @return калорийность, ккал
     */
    public double getCalories() {
        return 4 * proteins + 9 * fats + 4 * carbohydrates;
    }

    @Override
    public String toString() {
        return String.format("Б=%.1f, Ж=%.1f, У=%.1f (%.1f ккал)",
                proteins, fats, carbohydrates, getCalories());
    }
}