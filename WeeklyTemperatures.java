import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class WeeklyTemperatures {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temps = new ArrayList<>();

        // Populate days of the week
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");

        System.out.println("Enter the average temperature for each day of the week.");

        // Collect temperatures for each day
        for (String day : days) {
            Double temp = null;
            while (temp == null) {
                System.out.print(day + ": ");
                String input = scanner.nextLine().trim();
                try {
                    temp = Double.parseDouble(input);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number. Please enter a numeric temperature (e.g., 72.5).");
                }
            }
            temps.add(temp);
        }

        // Query loop
        while (true) {
            System.out.println();
            System.out.print("Enter a day (Monday-Sunday), 'week' to show all and weekly average, or 'exit' to quit: ");
            String command = scanner.nextLine().trim();

            if (command.equalsIgnoreCase("exit")) {
                System.out.println("Exiting program. Goodbye.");
                break;
            } else if (command.equalsIgnoreCase("week")) {
                System.out.println("\nTemperatures for the week:");
                double sum = 0.0;
                for (int i = 0; i < days.size(); i++) {
                    System.out.printf("%-9s : %.2f%n", days.get(i), temps.get(i));
                    sum += temps.get(i);
                }
                double average = sum / temps.size();
                System.out.printf("Weekly average temperature: %.2f%n", average);
            } else {
                // Find day index (case-insensitive)
                int index = -1;
                for (int i = 0; i < days.size(); i++) {
                    if (days.get(i).equalsIgnoreCase(command)) {
                        index = i;
                        break;
                    }
                }
                if (index >= 0) {
                    System.out.printf("%s : %.2f%n", days.get(index), temps.get(index));
                } else {
                    System.out.println("Invalid day entered. Please enter Monday, Tuesday, ..., Sunday, 'week', or 'exit'.");
                }
            }
        }

        scanner.close();
    }
}