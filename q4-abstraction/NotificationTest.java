// Name: Stella Eshun | Student ID: 22438728 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        
        NotificationService service = new NotificationService();
        String longMessage = "Reminder: " + "Please register your courses. ".repeat(6);

        service.add(new SmsNotification("0241234567", "Class starts at 8am"));
        service.add(new SmsNotification("0551234567", longMessage));
        service.add(new SmsNotification("12345", "This should fail"));
        service.add(new EmailNotification("student@ug.edu.gh", "Your results are ready"));
        service.add(new PushNotification("tok_abc12345", "New notice on the portal"));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));
        service.scheduleAll("2027-01-10 09:00");
    }
}