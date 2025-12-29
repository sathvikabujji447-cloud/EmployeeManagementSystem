import java.sql.*;
import java.util.Scanner;

class EmployeeManagement {

    static Connection con;

    // Connect to SQLite DB
    static void connect() throws Exception {
        Class.forName("org.sqlite.JDBC");
        con = DriverManager.getConnection("jdbc:sqlite:C:/SqlLite/univ.db");
    }

    // Insert Employee
    static void insertEmployee(Scanner sc) throws Exception {
        String sql = "INSERT INTO Employee VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Employee ID: ");
        ps.setInt(1, sc.nextInt());
        sc.nextLine();

        System.out.print("Name: ");
        ps.setString(2, sc.nextLine());

        System.out.print("Department: ");
        ps.setString(3, sc.nextLine());

        System.out.print("Salary: ");
        ps.setInt(4, sc.nextInt());

        ps.executeUpdate();
        System.out.println("Employee inserted successfully.\n");
        ps.close();
    }

    // View Employees
    static void viewEmployee() throws Exception {
        String sql = "SELECT * FROM Employee";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        System.out.println("\nID   Name        Department     Salary");
        System.out.println("---------------------------------------");

        while (rs.next()) {
            System.out.println(
                rs.getInt("EmpId") + "   " +
                rs.getString("Name") + "   " +
                rs.getString("Department") + "   " +
                rs.getInt("Salary")
            );
        }
        rs.close();
        ps.close();
    }

    // Search Employee
    static void searchEmployee(Scanner sc) throws Exception {
        String sql = "SELECT * FROM Employee WHERE EmpId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Employee ID: ");
        ps.setInt(1, sc.nextInt());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println(
                rs.getInt(1) + " " +
                rs.getString(2) + " " +
                rs.getString(3) + " " +
                rs.getInt(4)
            );
        } else {
            System.out.println("Employee not found.");
        }

        rs.close();
        ps.close();
    }

    // Update Salary
    static void updateSalary(Scanner sc) throws Exception {
        String sql = "UPDATE Employee SET Salary=? WHERE EmpId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("New Salary: ");
        ps.setInt(1, sc.nextInt());

        System.out.print("Employee ID: ");
        ps.setInt(2, sc.nextInt());

        ps.executeUpdate();
        System.out.println("Salary updated.\n");
        ps.close();
    }

    // Delete Employee
    static void deleteEmployee(Scanner sc) throws Exception {
        String sql = "DELETE FROM Employee WHERE EmpId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Employee ID: ");
        ps.setInt(1, sc.nextInt());

        ps.executeUpdate();
        System.out.println("Employee deleted.\n");
        ps.close();
    }

    public static void main(String[] args) throws Exception {
        connect();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Employee Management ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: insertEmployee(sc); break;
                case 2: viewEmployee(); break;
                case 3: searchEmployee(sc); break;
                case 4: updateSalary(sc); break;
                case 5: deleteEmployee(sc); break;
                case 6: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice");
            }
        } while (choice != 6);

        con.close();
        sc.close();
    }
}
