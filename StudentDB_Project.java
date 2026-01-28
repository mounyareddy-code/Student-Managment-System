import java.sql.*;

// Import Scanner class to take input from user
import java.util.Scanner;

// Main class of the project
public class StudentDBProject {

    // Main method – program starts execution from here
    public static void main(String[] args) {

        // Database connection URL
        // jdbc:mysql -> JDBC driver for MySQL
        // localhost -> MySQL is running on this computer
        // 3306 -> default MySQL port
        // studentdb_project -> database name
        String url = "jdbc:mysql://localhost:3306/studentdb_project";

        // MySQL username
        String user = "root";

        // MySQL password
        String password = "Mounya@6267";

        // Scanner object to take input from keyboard
        Scanner sc = new Scanner(System.in);

        try {
            // Establish connection between Java and MySQL database
            Connection con = DriverManager.getConnection(url, user, password);

            // Infinite loop to keep showing menu until user exits
            while (true) {

                // Display menu
                System.out.println("\n===== Student Database Menu =====");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Exit");
                System.out.print("Choose option: ");

                // Read user's choice
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                // Switch based on user choice
                switch (choice) {

                    // Case 1: Add Student
                    case 1:

                        // Take student name input
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();

                        // Take student age input
                        System.out.print("Enter age: ");
                        int age = sc.nextInt();
                        sc.nextLine(); // consume newline

                        // Take course input
                        System.out.print("Enter course: ");
                        String course = sc.nextLine();

                        // Take marks input
                        System.out.print("Enter marks: ");
                        double marks = sc.nextDouble();
                        sc.nextLine(); // consume newline

                        // SQL insert query with placeholders (?)
                        String insertQuery =
                                "INSERT INTO student(name, age, course, marks) VALUES (?,?,?,?)";

                        // Prepare SQL statement
                        PreparedStatement ps = con.prepareStatement(insertQuery);

                        // Set values into the query
                        ps.setString(1, name);     // first ? → name
                        ps.setInt(2, age);         // second ? → age
                        ps.setString(3, course);  // third ? → course
                        ps.setDouble(4, marks);   // fourth ? → marks

                        // Execute insert query
                        ps.executeUpdate();

                        // Success message
                        System.out.println("Student added successfully!");
                        break;

                    // Case 2: View all students
                    case 2:

                        // SQL select query
                        String selectQuery = "SELECT * FROM student";

                        // Create Statement object
                        Statement st = con.createStatement();

                        // Execute select query and store result in ResultSet
                        ResultSet rs = st.executeQuery(selectQuery);

                        // Display header
                        System.out.println("\n--- Student Records ---");

                        // Loop through each row in ResultSet
                        while (rs.next()) {

                            // Print each column value from current row
                            System.out.println(
                                    rs.getInt("id") + " | " +
                                    rs.getString("name") + " | " +
                                    rs.getInt("age") + " | " +
                                    rs.getString("course") + " | " +
                                    rs.getDouble("marks")
                            );
                        }
                        break;

                    // Case 3: Exit program
                    case 3:

                        // Print exit message
                        System.out.println("Exiting...");

                        // Close database connection
                        con.close();

                        // Exit program
                        System.exit(0);

                    // Default case for invalid choice
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }

        } catch (Exception e) {
            // Print error if any exception occurs
            e.printStackTrace();
        }

        // Close Scanner object
        sc.close();
    }
}
