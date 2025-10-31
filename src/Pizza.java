public class Pizza extends Product implements Discountable {

    private String size; // "Small", "Medium", "Large"

    public Pizza(String name, double price, String size) {
        super(name, price);
        this.size = size;
    }

    @Override
    public String getInfo() {
        return "Pizza " + this.getName() + " (" + this.size + ") - " + this.getPrice() + " UAH";
    }

    @Override
    public double applyDiscount(double percent) {
        return this.getPrice() - (this.getPrice() * percent / 100.0);
    }
}