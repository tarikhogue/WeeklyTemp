import java.util.ArrayList;
import java.util.Scanner;

public class WeeklyTemp {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temperatures = new ArrayList<>();

        // add days of the week
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");

        // get temperature for each day
        for (int i = 0; i < days.size(); i++) {
            System.out.print("Enter average temperature for " + days.get(i) + ": ");
            double temp = input.nextDouble();
            temperatures.add(temp);
        }

        input.nextLine(); // clear leftover newline

        // ask user for a day or "week"
        System.out.print("\nEnter a day of the week or type \"week\": ");
        String userChoice = input.nextLine();

        boolean found = false;

        // check if user entered a day
        for (int i = 0; i < days.size(); i++) {
            if (userChoice.equalsIgnoreCase(days.get(i))) {
                System.out.println(days.get(i) + ": " + temperatures.get(i));
                found = true;
                break;
            }
        }

        // if user entered "week", show all temps and average
        if (userChoice.equalsIgnoreCase("week")) {
            double total = 0;

            System.out.println("\nWeekly Temperatures:");
            for (int i = 0; i < days.size(); i++) {
                System.out.println(days.get(i) + ": " + temperatures.get(i));
                total += temperatures.get(i);
            }

            double average = total / temperatures.size();
            System.out.println("Weekly Average: " + average);
        } 

        // if input was not a valid day or week
        else if (!found) {
            System.out.println("Invalid input.");
        }

        input.close();
    }
}