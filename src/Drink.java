public class Drink extends Product implements Discountable {

    private boolean isCold; // true = холодний, false = гарячий

    public Drink(String name, double price, boolean isCold) {
        super(name, price);
        this.isCold = isCold;
    }

    @Override
    public String getInfo() {
        String tempType = isCold ? "cold" : "hot";
        return this.getName() + " [" + tempType + "] - " + this.getPrice() + " UAH";
    }

    @Override
    public double applyDiscount(double percent) {
        return this.getPrice() - (this.getPrice() * percent / 100.0);
    }
}