import java.util.Scanner;
// ABSTRACT CLASS
abstract class NutritionItem{
    String name;
    double calories, protein, carbs, fat;
    String servingSize;

    NutritionItem(String name,double calories,double protein,double carbs,double fat,String servingSize){
        this.name = name;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.servingSize = servingSize;
    }
    abstract void displayDetails();
}
// INHERITANCE
class Food extends NutritionItem{

    Food(String name,double calories,double protein,double carbs,double fat,String servingSize){
        super(name,calories,protein,carbs,fat,servingSize);
    }
    // POLYMORPHISM
    void displayDetails(){
        System.out.println("Food: " + name);
        System.out.println("Serving: " + servingSize);
        System.out.println("Calories: " + Main.format(calories));
        System.out.println("Protein: " + Main.format(protein));
        System.out.println("Carbs: " + Main.format(carbs));
        System.out.println("Fat: " + Main.format(fat));
        System.out.println("----------------------");
    }
}
// MEAL CLASS
class Meal{
    String mealName;
    NutritionItem[] foods = new NutritionItem[100];
    double[] quantities = new double[100];
    int count = 0;

    Meal(String mealName){
        this.mealName = mealName;
    }

    void addFood(NutritionItem food,double quantity){
        if (count < foods.length){
            foods[count] = food;
            quantities[count] = quantity;
            count++;
            System.out.println("Food added successfully!");
        } 
        else {
            System.out.println("Meal is full!");
        }
    }

    // Returns {calories, protein, carbs, fat} for this meal
    double[] getTotals(){
        double[] total = new double[4];
        for (int i=0;i<count;i++) {
            total[0] += foods[i].calories*quantities[i];
            total[1] += foods[i].protein*quantities[i];
            total[2] += foods[i].carbs*quantities[i];
            total[3] += foods[i].fat*quantities[i];
        }
        return total;
    }

    void displayMeal(){
        System.out.println("\n" + mealName + "Summary");

        if (count==0){
            System.out.println("No food added yet.");
            return;
        }

        for (int i=0;i<count;i++) {
            System.out.println(foods[i].name + " x " + Main.format(quantities[i]));
        }

        double[] total = getTotals();
        System.out.println("Calories: " + Main.format(total[0]));
        System.out.println("Protein: " + Main.format(total[1]));
        System.out.println("Carbs: " + Main.format(total[2]));
        System.out.println("Fat: " + Main.format(total[3]));
    }
}

// NUTRITION TARGET CLASS
class NutritionTarget{
    double[] goal; // {calories, protein, carbs, fat}

    NutritionTarget(double calories,double protein,double carbs,double fat){
        goal = new double[] {calories,protein,carbs,fat};
    }

    void compare(String name,double target,double actual){
        System.out.println("\n" + name);
        System.out.println("Target: " + Main.format(target));
        System.out.println("Consumed: " + Main.format(actual));

        double remaining = target-actual;

        if (remaining>0.000001){
            System.out.println("Remaining: " + Main.format(remaining));
        } else if (remaining < -0.000001) {
            System.out.println("Exceeded: " + Main.format(-remaining));
        } else {
            System.out.println("Target Achieved!");
        }
    }

    void compareAll(double[] actual){
        compare("Calories",goal[0],actual[0]);
        compare("Protein", goal[1],actual[1]);
        compare("Carbs", goal[2],actual[2]);
        compare("Fat", goal[3],actual[3]);
    }
}

// MAIN CLASS
public class Main{

    static Scanner sc = new Scanner(System.in);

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

    // DECIMAL FORMATTING
    static String format(double value){
        return String.format(java.util.Locale.US,"%.2f",value);
    }

    // INTEGER INPUT VALIDATION
    static int readInt(){
        while(true){
            try{
                return Integer.parseInt(sc.nextLine());
            }
             catch(NumberFormatException e){
                System.out.print("Enter a valid whole number: ");
            }
        }
    }

    // DOUBLE INPUT VALIDATION
    static double readDouble(){
        while(true){
            try{
                double value = Double.parseDouble(sc.nextLine());
                if (Double.isFinite(value)){
                    return value;
                }
                System.out.print("Enter a valid finite number: ");
            } 
            catch (NumberFormatException e){
                System.out.print("Enter a valid number: ");
            }
        }
    }

    // Adds up all meals -> {calories, protein, carbs, fat}
    static double[] dayTotals(){
        double[] total = new double[4];
        for (Meal m : meals) {
            double[] t = m.getTotals();
            for (int i=0;i<4;i++){
                total[i] += t[i];
            }
        }
        return total;
    }

    static void displayMenu(){
        System.out.println("\n===== MEAL NUTRITION SYSTEM =====");
        System.out.println("1. View Food Catalogue");
        System.out.println("2. Add Food to Meal");
        System.out.println("3. View Daily Summary");
        System.out.println("4. Set Nutrition Target");
        System.out.println("5. Compare Nutrition Target");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    static void displayCatalogue(){
        System.out.println("\n===== FOOD CATALOGUE =====");
        for (int i=0;i<catalogue.length;i++) {
            System.out.println((i + 1) + ".");
            catalogue[i].displayDetails();
        }
    }

    static void addFood(){
        displayCatalogue();

        System.out.print("Select food number: ");
        int foodNumber = readInt();
        if (foodNumber<1 || foodNumber>catalogue.length) {
            System.out.println("Invalid food number!");
            return;
        }

        System.out.println("\nSelect Meal:");
        System.out.println("1. Breakfast");
        System.out.println("2. Lunch");
        System.out.println("3. Dinner");

        System.out.print("Enter meal number: ");
        int mealNumber = readInt();
        if (mealNumber<1 || mealNumber>meals.length) {
            System.out.println("Invalid meal number!");
            return;
        }

        System.out.print("Enter quantity in servings: ");
        double quantity = readDouble();
        if (quantity<=0){
            System.out.println("Invalid quantity!");
            return;
        }

        meals[mealNumber - 1].addFood(catalogue[foodNumber - 1], quantity);
    }

    static void dailySummary(){
        System.out.println("\n===== DAILY SUMMARY =====");

        for (Meal m : meals){
            m.displayMeal();
        }

        double[] total = dayTotals();
        System.out.println("\n===== TOTAL DAILY NUTRITION =====");
        System.out.println("Calories: " + format(total[0]));
        System.out.println("Protein: " + format(total[1]));
        System.out.println("Carbs: " + format(total[2]));
        System.out.println("Fat: " + format(total[3]));
    }

    static void setTarget(){
        System.out.print("Enter Calories Target: ");
        double cal = readDouble();
        System.out.print("Enter Protein Target: ");
        double pro = readDouble();
        System.out.print("Enter Carbs Target: ");
        double carb = readDouble();
        System.out.print("Enter Fat Target: ");
        double fat = readDouble();

        if (cal<=0 || pro<=0 || carb<=0 || fat<=0){
            System.out.println("Invalid target! Values must be positive.");
            return;
        }

        target = new NutritionTarget(cal,pro,carb,fat);
        System.out.println("Nutrition Target Set Successfully!");
    }

    static void compareTarget(){
        if (target == null){
            System.out.println("Please set nutrition target first!");
            return;
        }
        target.compareAll(dayTotals());
    }

    public static void main(String[] args){
        int choice;
        do{
            displayMenu();
            choice = readInt();

            switch(choice){
                case 1: displayCatalogue(); 
                    break;
                case 2: addFood(); 
                    break;
                case 3: dailySummary();
                     break;
                case 4: setTarget();
                     break;
                case 5: compareTarget();
                     break;
                case 6: System.out.println("Thank You!");
                     break;
                default:
                     System.out.println("Invalid Choice!");
            }
        } while(choice!=6);
        sc.close();
    }
}
