
public class Menu {
    public static void main(String[] args) {
        MealOrder db = new MealOrder("Deluxe", "7-up", "Chili");
        db.addBurgerTopping("AVOCADO", "BACON", "LETTUCE", "CHEESE", "MAYO");
        db.setDrinkSize("SMALL");
        db.printItemizedList();
    }
}