public class MealOrder {
    private Burger burger;
    private Item drink;
    private Item side;

    public MealOrder(){
        this("Regular", "Cock", "Fries");
    }

    public MealOrder(String burgerType, String drinkType, String sideType){
        if(burgerType.equalsIgnoreCase("deluxe")){
            this.burger = new DeluxeBurger(burgerType,8.5);
        }else{
            this.burger = new Burger(burgerType, 4.0);
        }
        this.drink = new Item("Drink", drinkType, 1.00);
        this.side = new Item("Side", sideType, 1.50);
    }
    public double getTotalPrice(){
        if(burger instanceof DeluxeBurger){
            return burger.getAdjustedPrice();
        }

        return side.getAdjustedPrice() + drink.getAdjustedPrice() + burger.getAdjustedPrice();
    }

    public void printItemizedList(){
        burger.printName();
        if(burger instanceof DeluxeBurger){
            Item.printName(drink.getName(),0);
            Item.printName(side.getName(),0);
        }else{
            drink.printName();
            side.printName();
        }
        System.out.println("-".repeat(30));
        Item.printName("TOTAL PRICE", getTotalPrice());
    }

    public void addBurgerTopping(String extra1, String extra2, String extra3){
        burger.addToppings(extra1, extra2, extra3);
    }
    public void addBurgerTopping(String extra1, String extra2, String extra3, String extra4, String extra5){
        if (burger instanceof DeluxeBurger db){
            db.addToppings(extra1, extra2, extra3, extra4, extra5);
        }
        else{
            burger.addToppings(extra1, extra2, extra3);
        }
    }

    public void setDrinkSize(String size){
     drink.setSize(size);   
    }
}
