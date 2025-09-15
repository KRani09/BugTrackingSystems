import java.sql.*;
import java.util.Scanner;

public class BugTrackingSystem {

    static final String DB_URL = "jdbc:mysql://localhost:3306/bugtracker"; // create DB 'bugtracker'
    static final String USER = "root";
    static final String PASS = "your_password";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Scanner sc = new Scanner(System.in)) {

            System.out.println("=== Bug Tracking System ===");
            while (true) {
                System.out.println("1. Report Bug");
                System.out.println("2. View All Bugs");
                System.out.println("3. Update Bug Status");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        reportBug(conn, sc);
                        break;
                    case 2:
                        viewBugs(conn);
                        break;
                    case 3:
                        updateBugStatus(conn, sc);
                        break;
                    case 4:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void reportBug(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Bug Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Description: ");
        String desc = sc.nextLine();
        System.out.print("Enter Priority (High/Medium/Low): ");
        String priority = sc.nextLine();

        String sql = "INSERT INTO bugs(title, description, priority, status) VALUES (?, ?, ?, 'Open')";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.setString(2, desc);
            ps.setString(3, priority);
            ps.executeUpdate();
            System.out.println("Bug reported successfully!\n");
        }
    }

    private static void viewBugs(Connection conn) throws SQLException {
        String sql = "SELECT * FROM bugs";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            System.out.printf("%-5s %-20s %-10s %-10s %-30s\n", "ID", "Title", "Priority", "Status", "Description");
            System.out.println("----------------------------------------------------------------------------------");
            while (rs.next()) {
                System.out.printf("%-5d %-20s %-10s %-10s %-30s\n",
                        rs.getInt("id"), rs.getString("title"), rs.getString("priority"),
                        rs.getString("status"), rs.getString("description"));
            }
            System.out.println();
        }
    }

    private static void updateBugStatus(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Bug ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new Status (Open/In Progress/Resolved/Closed): ");
        String status = sc.nextLine();

        String sql = "UPDATE bugs SET status=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Bug status updated successfully!\n");
            else
                System.out.println("Bug ID not found!\n");
        }
    }
}


