package jdbcapplication;
import java.sql.*;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Main1{
    public static void main(String[] args) {

        try { 
            String url = "jdbc:sqlite:C:\\Users\\gneta\\Desktop\\sql\\kuppam.db";
            Scanner sc = new Scanner(System.in);
            Connection con = DriverManager.getConnection(url);
            String updateSql = "UPDATE emp_master SET address=? WHERE empno=?";
            PreparedStatement psUpdate = con.prepareStatement(updateSql);
            psUpdate.setString(1, "tvk nagar");
            psUpdate.setInt(2, 103);
            psUpdate.executeUpdate();

            String sql = "INSERT INTO emp_master(empno,name,address,city,pincode) VALUES(?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            String res = "SELECT *FROM emp_master";
            PreparedStatement ps1 = con.prepareStatement(res);
            ResultSet rs = ps1.executeQuery();

            while (rs.next())
            {
                int id = rs.getInt("empno");
                String name = rs.getString("name");
                String address = rs.getString("address");
                String city = rs.getString("city");
                int pin = rs.getInt("pincode");

                System.out.println(id + "  " + name + "  " + address  + "  " + city  + "  "+ pin);
            }

            System.out.println("Enter Number of employees");
            int n = sc.nextInt();

            for (int i=1; i<=n; i++)
            {
                System.out.println("Enter Emp ID");
                int emp_no = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter your name");
                String name = sc.nextLine();

                System.out.println("Enter your Address");
                String address = sc.nextLine();

                System.out.println("Enter your city");
                String city = sc.nextLine();

                System.out.println("Enter your pincode");
                int pin = sc.nextInt();

                ps.setInt(1, emp_no);
                ps.setString(2, name);
                ps.setString(3, address);
                ps.setString(4, city);
                ps.setInt(5, pin);

                ps.executeUpdate();
                System.out.println("Inserted successfully");
            }

            ps.close();
            
            ps1.close();
            psUpdate.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}