public class Main {
    public static void main(String[] args) {

        // 1. Створюємо товари
        System.out.println("Створюємо товари...");
        Pizza p1 = new Pizza("Margherita", 189.0, "Large");
        Pizza p2 = new Pizza("Pepperoni", 210.0, "Medium");
        Drink d1 = new Drink("Cola", 45.0, true); // true = cold
        Drink d2 = new Drink("Tea", 30.0, false); // false = hot

        // 2. Показуємо знижку
        System.out.println("\nПеревірка знижки:");
        System.out.println("Звичайна ціна: " + p1.getPrice());
        double newPrice = p1.applyDiscount(10); // 10%
        System.out.println("Ціна зі знижкою 10%: " + newPrice);

        // 3. Створюємо два кошики
        Cart<Pizza> pizzaCart = new Cart<>();
        Cart<Drink> drinkCart = new Cart<>();

        // 4. Додаємо товари
        pizzaCart.addItem(p1);
        pizzaCart.addItem(p2);

        drinkCart.addItem(d1);
        drinkCart.addItem(d2);

        // 5. Друкуємо вміст кожного кошика, використовуючи ЛЯМБДИ

        // Лямбда 1: просто використовуємо стандартний .getInfo()
        String pizzasText = pizzaCart.printCart(
                item -> item.getInfo()
        );

        // Лямбда 2: додаємо префікс "Drink: "
        String drinksText = drinkCart.printCart(
                drink -> "Drink: " + drink.getInfo()
        );

        System.out.println("\n=== Pizza cart ===");
        System.out.print(pizzasText);

        System.out.println("=== Drink cart ===");
        System.out.print(drinksText);

        // 6. Виводимо кількість елементів
        System.out.println("\n=== Кількість ===");
        System.out.println("Pizza count = " + pizzaCart.getCount());
        System.out.println("Drink count = " + drinkCart.getCount());
    }
}