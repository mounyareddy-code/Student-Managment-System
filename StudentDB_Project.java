import java.sql.*;
import java.util.Scanner;

public class StudentDB_Project {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";       // change if needed
        String password = "Mounya@6267";   // enter your password

        var sc = new Scanner(System.in);

        try {
            // 1. Connect to Database
            Connection con = DriverManager.getConnection(url, user, password);

            while (true) {
                System.out.println("\n===== Student Database Menu =====");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Exit");
                System.out.print("Choose option: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter marks: ");
                        double marks = sc.nextDouble();
                        sc.nextLine();

                        String insertQuery = "INSERT INTO students(name, age, course, marks) VALUES (?,?,?,?)";
                        PreparedStatement ps = con.prepareStatement(insertQuery);

                        ps.setString(1, name);
                        ps.setInt(2, age);
                        ps.setString(3, course);
                        ps.setDouble(4, marks);

                        ps.executeUpdate();
                        System.out.println("Student added successfully!");
                        break;

                    case 2:
                        String selectQuery = "SELECT * FROM student";
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery(selectQuery);

                        System.out.println("\n--- Student Records ---");
                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getString("course") + " | " +
                                rs.getDouble("marks")
                            );
                        }
                        break;

                    case 3:
                        System.out.println("Exiting...");
                        con.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}