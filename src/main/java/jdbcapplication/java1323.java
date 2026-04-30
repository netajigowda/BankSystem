package jdbcapplication;

import java.sql.*;
import java.util.Scanner;

public class java1323{

    public static void main(String[] args) {

        String url = "jdbc:sqlite:kuppam.db";

        try {
            Connection con = DriverManager.getConnection(url);
            Scanner sc = new Scanner(System.in);

            // Create table
            Statement st = con.createStatement();
            st.execute("CREATE TABLE IF NOT EXISTS students(empno INTEGER PRIMARY KEY, empname TEXT)");

            int choice;

            do {
                System.out.println("\n1. Add");
                System.out.println("2. Display");
                System.out.println("3. Update");
                System.out.println("4. Delete");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Emp No: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Emp Name: ");
                        String name = sc.nextLine();

                        PreparedStatement ps1 = con.prepareStatement(
                            "INSERT INTO students(empno, empname) VALUES(?, ?)"
                        );
                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.executeUpdate();

                        System.out.println("Record Added");
                        break;

                    case 2:
                        PreparedStatement ps2 = con.prepareStatement("SELECT * FROM students");
                        ResultSet rs = ps2.executeQuery();

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("empno") + " | " +
                                rs.getString("empname")
                            );
                        }
                        break;

                    case 3:
                        System.out.print("Enter Emp No to update: ");
                        int uid = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        PreparedStatement ps3 = con.prepareStatement(
                            "UPDATE students SET empname=? WHERE empno=?"
                        );
                        ps3.setString(1, newName);
                        ps3.setInt(2, uid);
                        ps3.executeUpdate();

                        System.out.println("Record Updated");
                        break;

                    case 4:
                        System.out.print("Enter Emp No to delete: ");
                        int did = sc.nextInt();

                        PreparedStatement ps4 = con.prepareStatement(
                            "DELETE FROM students WHERE empno=?"
                        );
                        ps4.setInt(1, did);
                        ps4.executeUpdate();

                        System.out.println("Record Deleted");
                        break;

                    case 5:
                        System.out.println("Program Ended");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (choice != 5);

            sc.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}