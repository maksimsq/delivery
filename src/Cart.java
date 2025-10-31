import java.util.function.Function;

public class Cart <T> {
    private T[] items;
    private int count;
    private static final int DEFAULT_CAPACITY = 10;

    public Cart() {
        this.items = (T[]) new Object[DEFAULT_CAPACITY];
        this.count = 0;
    }

    public void addItem(T item) {
        if (count < items.length) {
            items[count] = item;
            count++;
        }
        else {
            System.out.println("Помилка! Кошик заповнений. Елемент не додано.");
        }
    }

    public int getCount() {
        return count;
    }

    public String printCart(Function<T, String> formatter) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < count; i++) {
            String formattedItem = formatter.apply(items[i]);
            sb.append(formattedItem).append("\n");
        }
        return sb.toString();
    }
}