import java.sql.*;
import java.util.Scanner;

public class TaskManagerMySQL {

    static final String URL =
            "jdbc:mysql://localhost:3306/taskdb";
    static final String USER = "root";
    static final String PASSWORD = "sethu mama";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n=== TASK MANAGER ===");
            System.out.println("1. Create Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    createTask(sc);
                    break;

                case 2:
                    readTasks();
                    break;

                case 3:
                    updateTask(sc);
                    break;

                case 4:
                    deleteTask(sc);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                URL, USER, PASSWORD);
    }

    static void createTask(Scanner sc) {

        try {
            System.out.print("Task Name: ");
            String name = sc.nextLine();

            System.out.print("Status: ");
            String status = sc.nextLine();

            Connection con = getConnection();

            String sql =
                    "INSERT INTO tasks(task_name,status) VALUES (?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, status);

            ps.executeUpdate();

            System.out.println("Task Added Successfully!");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void readTasks() {

        try {
            Connection con = getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM tasks");

            System.out.println("\nID\tTASK\tSTATUS");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "\t" +
                        rs.getString("task_name") + "\t" +
                        rs.getString("status"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void updateTask(Scanner sc) {

        try {
            System.out.print("Enter Task ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("New Task Name: ");
            String name = sc.nextLine();

            Connection con = getConnection();

            String sql =
                    "UPDATE tasks SET task_name=? WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Task Updated!");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void deleteTask(Scanner sc) {

        try {
            System.out.print("Enter Task ID: ");
            int id = sc.nextInt();

            Connection con = getConnection();

            String sql =
                    "DELETE FROM tasks WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Task Deleted!");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}