import java.text.NumberFormat;

public class MonthSalesApp {

    public static void main(String[] args) {
        System.out.println("Monthly Sales\n");
        
        // declare monthNames and monthSales arrays
        String[] monthNames = {"January", "February", "March", "April", "May", "June",
                               "July", "August", "September", "October", "November", "December"};
        double[] monthSales = {1000.00, 1200.50, 1100.75, 1300.25, 1250.00, 1400.00,
                               1500.50, 1600.75, 1700.25, 1800.00, 1900.50, 2000.75};

        // get currency formatting
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        
        // get one or more months
        String choice = "y";
        while (choice.equalsIgnoreCase("y")) {
            // get the input from the user
            int monthNumber = Console.getInt("Enter month number: ");
            
            // validate input
            if (monthNumber < 1 || monthNumber > 12) {
                Console.displayLine("Invalid month number. Try again.");
                continue;                
            }
            
            // get the index number for the month
            int index = monthNumber - 1;
            // and display the month name and sales
            Console.displayLine("Sales for " + monthNames[index] + ": " + currency.format(monthSales[index]));

            // check if the user wants to continue
            choice = Console.getString("Continue? (y/n): ");
            Console.displayLine();
        }
        
        // display the total sales for the year
        double totalSales = 0; 
        for (double sale : monthSales) {
            totalSales += sale;
        }

        Console.displayLine();
        Console.displayLine("Total sales: " + currency.format(totalSales));
    }    

}
