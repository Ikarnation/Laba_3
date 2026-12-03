package ru.example.food;


public abstract class Food {

    private final String name;
    private final boolean edible;
    private final Nutrition nutrition;

    /**
     * @param name      название продукта
     * @param edible    съедобен ли продукт
     * @param nutrition пищевая ценность (композиция)
     */
    protected Food(String name, boolean edible, Nutrition nutrition) {
        this.name = name;
        this.edible = edible;
        this.nutrition = nutrition;
    }

    public String getName()        { return name; }
    public boolean isEdible()      { return edible; }
    public Nutrition getNutrition(){ return nutrition; }

     * @return калорийность, ккал на 100 г
     */
    public double getEnergyValue() {
        return nutrition.getCalories();
    }

    @Override
    public String toString() {
        return String.format("%-12s | съедобное: %-5s | %s",
                name, edible ? "да" : "нет", nutrition);
    }
}