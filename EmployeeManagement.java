
import java.sql.*;
import java.util.Scanner;

public class EmployeeManagement {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "root";

        Scanner sc = new Scanner(System.in);

        try {
            // Establish Connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Designation: ");
            String designation = sc.nextLine();
            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();
            System.out.print("Enter Department: ");
            String department = sc.nextLine();
            String insertQuery = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertQuery);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, designation);
            ps.setDouble(4, salary);
            ps.setString(5, department);
            int result = ps.executeUpdate();
            if (result > 0) {
                System.out.println("\nEmployee Inserted Successfully!");
            }
            String selectQuery = "SELECT * FROM employees";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(selectQuery);
            System.out.println("\n----- All Employees -----");
            while (rs.next()) {
                System.out.println("Employee ID: " + rs.getInt("employee_id"));
                System.out.println("Employee Name: " + rs.getString("employee_name"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("--------------------------");
            }
            System.out.print("\nEnter Employee ID to Search: ");
            int searchId = sc.nextInt();
            String searchQuery = "SELECT employee_name, designation, salary FROM employees WHERE employee_id = ?";
            PreparedStatement searchPs = con.prepareStatement(searchQuery);
            searchPs.setInt(1, searchId);
            ResultSet searchRs = searchPs.executeQuery();
            if (searchRs.next()) {
                System.out.println("\nEmployee Found!");
                System.out.println("Employee Name: " + searchRs.getString("employee_name"));
                System.out.println("Designation: " + searchRs.getString("designation"));
                System.out.println("Salary: " + searchRs.getDouble("salary"));
            } else {
                System.out.println("\nEmployee ID does not exist!");
            }
            searchRs.close();
            searchPs.close();
            rs.close();
            st.close();
            ps.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        sc.close();
    }
}
