
import java.util.Scanner;

public class BikeStation {

    private static final double BASE_PRICE = 500.0;
    private static final double SEAT_PRICE = 100.0;

    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0.0;

    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static void registerRental(Bike bike, double finalPrice) {

        totalOrdersCount++;
        totalRevenue += finalPrice;

        System.out.println("\nRental Registered");
        System.out.println("Customer: " + bike.getName());
        System.out.println("Bike type: " + bike.getBikeType());
        System.out.printf("Final price: %.2f RUB%n", finalPrice);
    }

    public static void printGlobalStats() {

        System.out.println("\nGlobal STATISTICS");
        System.out.println("Total rentals: " + totalOrdersCount);
        System.out.printf("Total revenue: %.2f RUB%n", totalRevenue);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Bike System");
        System.out.println("1. Automatic demonstration");
        System.out.println("2. Interactive rental");

        int mode = readInt(scanner, "Select mode: ", 1, 2);

        if (mode == 1) {
            runDemonstration();
        } else {
            runInteractive(scanner);
        }

        printGlobalStats();

        System.out.println("\nThank you for using!");

        scanner.close();
    }

    private static void runDemonstration() {

        ChildSeat seat = new ChildSeat("Standard Seat", SEAT_PRICE);
        Bike bike1 = new Bike("Customer 1", BASE_PRICE);
        Bike bike2 = new Bike("Customer 2", BASE_PRICE, "MOUNTAIN");
        Bike bike3 = new Bike("Customer 3", BASE_PRICE, "ELECTRIC");

        System.out.println("\nTest 1: Bike without child seat");

        registerRental(bike1, bike1.calculateFinalPrice());

        System.out.println("\nTest 2: Bike with child seat");

        registerRental(bike2, bike2.addSeat(seat));

        System.out.println("\nTest 3: Child under 3 years old");

        registerRental(bike3, bike3.addSeat(seat, 2));
    }

    private static void runInteractive(Scanner scanner) {

        boolean running = true;

        while (running) {

            System.out.println("\nNew Rental");

            String name;

            while (true) {
                System.out.print("Enter customer name: ");
                name = scanner.nextLine().trim();

                if (!name.isEmpty()) {
                    break;
                }

                System.out.println("[Error] Name cannot be empty.");
            }

            System.out.println("\nAvailable bikes:");
            System.out.println("1. City Bike - 500 RUB");
            System.out.println("2. Mountain Bike - 650 RUB");
            System.out.println("3. Electric Bike - 900 RUB");

            int choice = readInt(
                    scanner, "Select bike (1-3): ", 1, 3
            );

            String bikeType = switch (choice) {
                case 1 -> "CITY";
                case 2 -> "MOUNTAIN";
                case 3 -> "ELECTRIC";
                default -> "CITY";
            };

            Bike bike;

            if (choice == 1) {
                bike = new Bike(name, BASE_PRICE);
            } else {
                bike = new Bike(name, BASE_PRICE, bikeType);
            }

            double normalPrice = bike.calculateFinalPrice();
            double finalPrice = normalPrice;

            boolean wantsSeat = askYesNo(scanner, "Do you need a child seat? (yes/no): ");

            if (wantsSeat) {

                ChildSeat seat = new ChildSeat("Standard Seat", SEAT_PRICE);

                int age = readInt(scanner, "Enter child's age: ", 0, Integer.MAX_VALUE);

                finalPrice = bike.addSeat(seat, age);
            }

            System.out.println("\nRENTAL SUMMARY");
            System.out.println("Customer: " + name);
            System.out.println("Bike type: " + bikeType);

            System.out.printf("Bike price: %.2f RUB%n", normalPrice);

            System.out.printf("Child seat price: %.2f RUB%n", finalPrice - normalPrice);

            System.out.printf("Final price: %.2f RUB%n", finalPrice);

            boolean confirmed = askYesNo(scanner, "Confirm rental? (yes/no): ");

            if (confirmed) {
                registerRental(bike, finalPrice);
            } else {
                System.out.println("Rental cancelled.");
            }

            running = askYesNo(scanner, "\nRegister another rental? (yes/no): ");
        }
    }

    private static int readInt(
            Scanner scanner, String message, int min, int max
    ) {

        while (true) {
            System.out.print(message);

            try {
                int value = Integer.parseInt(scanner.nextLine().trim());

                if (value >= min && value <= max) {
                    return value;
                }

            } catch (NumberFormatException e) {
                //
            }

            System.out.println("[Error] Enter a valid number.");
        }
    }

    private static boolean askYesNo(
            Scanner scanner, String message
    ) {

        while (true) {

            System.out.print(message);
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("yes") || answer.equals("y")) {
                return true;
            }

            if (answer.equals("no") || answer.equals("n")) {
                return false;
            }

            System.out.println("[Error] Enter yes or no.");
        }
    }
}
