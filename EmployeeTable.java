import java.sql.*;
import java.util.Scanner;
public class EmployeeTable {
    static Connection con;
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "root");
            while (true) {
                System.out.println("\n1.Add Employee");
                System.out.println("2.Display Employees");
                System.out.println("3.Update Salary");
                System.out.println("4.Delete Employee");
                System.out.println("5.Column Details");
                System.out.println("6.Exit");
                System.out.print("Enter Choice: ");
                int ch = sc.nextInt();
                switch (ch) {
                    case 1:
                         addEmployee();
                          break;
                    case 2:
                         displayEmployees();
                          break;
                    case 3:
                         updateSalary();
                          break;
                    case 4:
                         deleteEmployee();
                          break;
                    case 5:
                         columnDetails();
                          break;
                    case 6:
                        con.close();
                        System.out.println("Exit");
                        return;
                    default:
                        System.out.println("Invalid Choice");
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    static void addEmployee() throws Exception {
        Statement st = con.createStatement();
        System.out.print("ID: ");
        int id = sc.nextInt();
        System.out.print("Name: ");
        String name = sc.next();
        System.out.print("Role: ");
        String role = sc.next();
        System.out.print("Date (YYYY-MM-DD): ");
        String date = sc.next();
        System.out.print("Salary: ");
        double sal = sc.nextDouble();
        String sql = "insert into employee values(" +
                id + ",'" + name + "','" + role + "','" + date + "'," + sal + ")";
        st.executeUpdate(sql);
        System.out.println("Inserted");
    }
    static void displayEmployees() throws Exception {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("select * from employee");
        while (rs.next()) {
            System.out.println(
                    rs.getInt(1) + " " +
                    rs.getString(2) + " " +
                    rs.getString(3) + " " +
                    rs.getString(4) + " " +
                    rs.getDouble(5));
        }
    }
    static void updateSalary() throws Exception {
        Statement st = con.createStatement();
        System.out.print("ID: ");
        int id = sc.nextInt();
        System.out.print("New Salary: ");
        double sal = sc.nextDouble();
        st.executeUpdate(
                "update employee set salary=" + sal +
                " where emp_id=" + id);
        System.out.println("Updated");
    }
    static void deleteEmployee() throws Exception {
        Statement st = con.createStatement();
        System.out.print("ID: ");
        int id = sc.nextInt();
        st.executeUpdate(
                "delete from employee where emp_id=" + id);
        System.out.println("Deleted");
    }
    static void columnDetails() throws Exception {
        Statement st = con.createStatement();
        System.out.println("Enter a Column name:");
        String col = sc.next();
        ResultSet rs = st.executeQuery("select " + col + " from employee");
        while (rs.next()) {
            System.out.println(rs.getString(1));
        }
    }
}