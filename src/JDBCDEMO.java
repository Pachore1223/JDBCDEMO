import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCDEMO {

//    1. load the driver class

//
public static void main(String[] args) {
    try {
        Class.forName(  "com.mysql.cj.jdbc.Driver");//load driver class
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/myschl","root","root");
        Statement statement=con.createStatement();
        String query="select * from student1";
        ResultSet rs= statement.executeQuery(query);
        System.out.println("READ DATA");
        while (rs.next()){
            System.out.println(
                rs.getInt("id") +"|" +
                        rs.getString("stdname") +"|"+
                        rs.getInt("age")
            );

        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}

