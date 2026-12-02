
public class Bike {

    private final String name;
    private final double basePrice;
    private final String bikeType;
    private ChildSeat appliedOption = null;

    public Bike(String name, double basePrice, String bikeType) {
        this.name = name;
        this.basePrice = basePrice;
        this.bikeType = bikeType;
    }

    public Bike(String name, double basePrice) {
        this(name, basePrice, "CITY");
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getBikeType() {
        return bikeType;
    }

    public ChildSeat getAppliedOption() {
        return appliedOption;
    }

    private double getTariffCoefficient() {
        return switch (bikeType.toUpperCase()) {
            case "CITY" -> 1.0;
            case "MOUNTAIN" -> 1.3;
            case "ELECTRIC" -> 1.8;
            default -> {
                System.out.println("[Warning] Unknown bike type.");
                yield 1.0;
            }
        };
    }

    public double calculateFinalPrice() {
        return basePrice * getTariffCoefficient();
    }

    public double calculateFinalPrice(ChildSeat seat) {
        appliedOption = seat;

        return calculateFinalPrice() + seat.getPrice();
    }

    public double calculateFinalPrice(ChildSeat seat, int age) {

        if (age < 0) {
            throw new IllegalArgumentException("Invalid child age.");
        }

        if (age < 3) {
            appliedOption = seat;
            System.out.println("[Info] Child seat is free.");
            return calculateFinalPrice();
        }

        return calculateFinalPrice(seat);
    }

    public double addSeat(ChildSeat seat) {
        return calculateFinalPrice(seat);
    }

    public double addSeat(ChildSeat seat, int age) {
        return calculateFinalPrice(seat, age);
    }
}
