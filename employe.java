import java.sql.*;
import java.util.Scanner;

public class meht {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/mits";
        String user = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            Statement st = con.createStatement();
            Scanner sc = new Scanner(System.in);

            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS employee(" +
                "empid INT PRIMARY KEY," +
                "ename VARCHAR(30)," +
                "salary DOUBLE," +
                "dept VARCHAR(20))"
            );

            int ch;

            do {
                System.out.println("\n===== EMPLOYEE MENU =====");
                System.out.println("1. Insert");
                System.out.println("2. Display");
                System.out.println("3. Update");
                System.out.println("4. Delete");
                System.out.println("5. Exit");
                System.out.print("Enter Choice: ");
                ch = sc.nextInt();

                switch (ch) {

                    case 1:
                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter Employee Name: ");
                        String name = sc.next();

                        System.out.print("Enter Salary: ");
                        double sal = sc.nextDouble();

                        System.out.print("Enter Department: ");
                        String dept = sc.next();

                        st.executeUpdate(
                            "INSERT INTO employee VALUES(" +
                            id + ",'" + name + "'," + sal + ",'" + dept + "')"
                        );

                        System.out.println("Record Inserted Successfully!");
                        break;

                    case 2:
                        ResultSet rs = st.executeQuery("SELECT * FROM employee");

                        System.out.println("\nEMPID\tENAME\tSALARY\tDEPT");
                        System.out.println("--------------------------------");

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("empid") + "\t" +
                                rs.getString("ename") + "\t" +
                                rs.getDouble("salary") + "\t" +
                                rs.getString("dept")
                            );
                        }
                        break;

                    case 3:
                        System.out.print("Enter Employee ID to Update: ");
                        int uid = sc.nextInt();

                        System.out.print("Enter New Salary: ");
                        double nsal = sc.nextDouble();

                        st.executeUpdate(
                            "UPDATE employee SET salary=" + nsal +
                            " WHERE empid=" + uid
                        );

                        System.out.println("Record Updated Successfully!");
                        break;

                    case 4:
                        System.out.print("Enter Employee ID to Delete: ");
                        int did = sc.nextInt();

                        st.executeUpdate(
                            "DELETE FROM employee WHERE empid=" + did
                        );

                        System.out.println("Record Deleted Successfully!");
                        break;

                    case 5:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (ch != 5);

            st.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
