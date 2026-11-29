import java.util.Scanner;
import java.util.Locale;

// ABSTRACT CLASS
abstract class NutritionItem {
    private String name;
    private double calories;
    private double protein;
    private double carbs;
    private double fat;
    private String servingSize;

    NutritionItem(String name, double calories, double protein,
                  double carbs, double fat, String servingSize) {
        this.name = name;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.servingSize = servingSize;
    }

    public String getName() {
        return name;
    }

    public double getCalories() {
        return calories;
    }

    public double getProtein() {
        return protein;
    }

    public double getCarbs() {
        return carbs;
    }

    public double getFat() {
        return fat;
    }

    public String getServingSize() {
        return servingSize;
    }

    abstract void displayDetails();
}

// INHERITANCE
class Food extends NutritionItem {

    Food(String name, double calories, double protein,
         double carbs, double fat, String servingSize) {
        super(name, calories, protein, carbs, fat, servingSize);
    }

    // POLYMORPHISM
    @Override
    void displayDetails() {
        System.out.println("Food: " + getName());
        System.out.println("Serving: " + getServingSize());
        System.out.println("Calories: " + Main.format(getCalories()));
        System.out.println("Protein: " + Main.format(getProtein()));
        System.out.println("Carbs: " + Main.format(getCarbs()));
        System.out.println("Fat: " + Main.format(getFat()));
        System.out.println("----------------------");
    }
}

// MEAL ENTRY CLASS
class MealEntry {
    private NutritionItem food;
    private double quantity;

    MealEntry(NutritionItem food, double quantity) {
        this.food = food;
        this.quantity = quantity;
    }

    public double getCalories() {
        return food.getCalories() * quantity;
    }

    public double getProtein() {
        return food.getProtein() * quantity;
    }

    public double getCarbs() {
        return food.getCarbs() * quantity;
    }

    public double getFat() {
        return food.getFat() * quantity;
    }

    public String getFoodName() {
        return food.getName();
    }

    public double getQuantity() {
        return quantity;
    }
}

// MEAL CLASS
class Meal {
    private String mealName;
    private MealEntry[] entries;
    private int count;

    Meal(String mealName) {
        this.mealName = mealName;
        entries = new MealEntry[100];
        count = 0;
    }

    public void addFood(NutritionItem food, double quantity) {
        if (count < entries.length) {
            entries[count] = new MealEntry(food, quantity);
            count++;
            System.out.println("Food added successfully!");
        } else {
            System.out.println("Meal is full!");
        }
    }

    public String getMealName() {
        return mealName;
    }

    public double getTotalCalories() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += entries[i].getCalories();
        }
        return total;
    }

    public double getTotalProtein() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += entries[i].getProtein();
        }
        return total;
    }

    public double getTotalCarbs() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += entries[i].getCarbs();
        }
        return total;
    }

    public double getTotalFat() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += entries[i].getFat();
        }
        return total;
    }

    public void displayMeal() {
        System.out.println("\n" + mealName + " Summary");

        if (count == 0) {
            System.out.println("No food added yet.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println(entries[i].getFoodName()
                    + " x " + Main.format(entries[i].getQuantity()));
        }

        System.out.println("Calories: " + Main.format(getTotalCalories()));
        System.out.println("Protein: " + Main.format(getTotalProtein()));
        System.out.println("Carbs: " + Main.format(getTotalCarbs()));
        System.out.println("Fat: " + Main.format(getTotalFat()));
    }
}

// NUTRITION TARGET CLASS
class NutritionTarget {
    private double calories;
    private double protein;
    private double carbs;
    private double fat;

    NutritionTarget(double calories, double protein,
                    double carbs, double fat) {
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
    }

    public void compare(String name, double target, double actual) {
        System.out.println("\n" + name);
        System.out.println("Target: " + Main.format(target));
        System.out.println("Consumed: " + Main.format(actual));

        double remaining = target - actual;

        if (remaining > 0.000001) {
            System.out.println("Remaining: " + Main.format(remaining));
        } else if (remaining < -0.000001) {
            System.out.println("Exceeded: " + Main.format(-remaining));
        } else {
            System.out.println("Target Achieved!");
        }
    }

    public void compareAll(double cal, double pro,
                           double carb, double fat) {
        compare("Calories", calories, cal);
        compare("Protein", protein, pro);
        compare("Carbs", carbs, carb);
        compare("Fat", this.fat, fat);
    }
}

// MAIN CLASS
public class Main {

    static Scanner sc = new Scanner(System.in);

    // DECIMAL FORMATTING
    public static String format(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    // INTEGER INPUT VALIDATION
    static int readInt() {
        while (true) {
            String input = sc.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid whole number: ");
            }
        }
    }

    // DOUBLE INPUT VALIDATION
    static double readDouble() {
        while (true) {
            String input = sc.nextLine();

            try {
                double value = Double.parseDouble(input);

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.print("Enter a valid finite number: ");

            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    // POLYMORPHISM
    static NutritionItem[] catalogue = {
        new Food("Rice", 130, 2.7, 28, 0.3, "100 g"),
        new Food("Egg", 72, 6.3, 0.4, 4.8, "1 piece"),
        new Food("Banana", 105, 1.3, 27, 0.4, "1 medium"),
        new Food("Milk", 153, 8, 12, 8, "250 ml"),
        new Food("Desserts", 300, 4, 45, 12, "1 serving")
    };

    static Meal[] meals = {
        new Meal("Breakfast"),
        new Meal("Lunch"),
        new Meal("Dinner")
    };

    static NutritionTarget target = null;

    static void displayMenu() {
        System.out.println("\n===== MEAL NUTRITION SYSTEM =====");
        System.out.println("1. View Food Catalogue");
        System.out.println("2. Add Food to Meal");
        System.out.println("3. View Daily Summary");
        System.out.println("4. Set Nutrition Target");
        System.out.println("5. Compare Nutrition Target");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    static void displayCatalogue() {
        System.out.println("\n===== FOOD CATALOGUE =====");

        for (int i = 0; i < catalogue.length; i++) {
            System.out.println((i + 1) + ".");
            catalogue[i].displayDetails();
        }
    }

    static void addFood() {
        displayCatalogue();

        System.out.print("Select food number: ");
        int foodNumber = readInt();

        if (foodNumber < 1 || foodNumber > catalogue.length) {
            System.out.println("Invalid food number!");
            return;
        }

        System.out.println("\nSelect Meal:");
        System.out.println("1. Breakfast");
        System.out.println("2. Lunch");
        System.out.println("3. Dinner");

        System.out.print("Enter meal number: ");
        int mealNumber = readInt();

        if (mealNumber < 1 || mealNumber > meals.length) {
            System.out.println("Invalid meal number!");
            return;
        }

        System.out.print("Enter quantity in servings: ");
        double quantity = readDouble();

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        meals[mealNumber - 1].addFood(
            catalogue[foodNumber - 1], quantity
        );
    }

    static void dailySummary() {
        double cal = 0;
        double pro = 0;
        double carb = 0;
        double fat = 0;

        System.out.println("\n===== DAILY SUMMARY =====");

        for (int i = 0; i < meals.length; i++) {
            meals[i].displayMeal();

            cal += meals[i].getTotalCalories();
            pro += meals[i].getTotalProtein();
            carb += meals[i].getTotalCarbs();
            fat += meals[i].getTotalFat();
        }

        System.out.println("\n===== TOTAL DAILY NUTRITION =====");
        System.out.println("Calories: " + format(cal));
        System.out.println("Protein: " + format(pro));
        System.out.println("Carbs: " + format(carb));
        System.out.println("Fat: " + format(fat));
    }

    static void setTarget() {
        System.out.print("Enter Calories Target: ");
        double cal = readDouble();

        System.out.print("Enter Protein Target: ");
        double pro = readDouble();

        System.out.print("Enter Carbs Target: ");
        double carb = readDouble();

        System.out.print("Enter Fat Target: ");
        double fat = readDouble();

        if (cal <= 0 || pro <= 0 || carb <= 0 || fat <= 0) {
            System.out.println("Invalid target! Values must be positive.");
            return;
        }

        target = new NutritionTarget(cal, pro, carb, fat);
        System.out.println("Nutrition Target Set Successfully!");
    }

    static void compareTarget() {
        if (target == null) {
            System.out.println("Please set nutrition target first!");
            return;
        }

        double cal = 0;
        double pro = 0;
        double carb = 0;
        double fat = 0;

        for (int i = 0; i < meals.length; i++) {
            cal += meals[i].getTotalCalories();
            pro += meals[i].getTotalProtein();
            carb += meals[i].getTotalCarbs();
            fat += meals[i].getTotalFat();
        }

        target.compareAll(cal, pro, carb, fat);
    }

    public static void main(String[] args) {

        int choice;

        do {
            displayMenu();
            choice = readInt();

            switch (choice) {

                case 1:
                    displayCatalogue();
                    break;

                case 2:
                    addFood();
                    break;

                case 3:
                    dailySummary();
                    break;

                case 4:
                    setTarget();
                    break;

                case 5:
                    compareTarget();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}