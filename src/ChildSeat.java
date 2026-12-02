
public class ChildSeat {

    private final String name;
    private double price;

    public ChildSeat(String name, double price) {
        this.name = name;
        setPrice(price);
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0 || !Double.isFinite(price)) {
            System.out.println("[Error] Invalid price.");
            this.price = 0.0;
        } else {
            this.price = price;
        }
    }
}
