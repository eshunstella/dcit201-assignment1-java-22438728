// Name: Stella Eshun | Student ID: 22438728 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"),
            new Taxi("GT-5678-24", 8.0, true),
            new IntercityBus("AS-2468-24", 50, 30.0, "STC"),
            new VipBus("GE-1357-24", 30, 40.0, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20)));
        }
    }
}