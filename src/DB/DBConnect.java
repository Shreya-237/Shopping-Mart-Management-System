

package DB;
import java.sql.*;
public class DBConnect {
    public Connection con;
    public PreparedStatement pstmt;
    public Statement stmt;
    public ResultSet rst;
    public DBConnect()
    {
        try
        {
            Class.forName("com.mysql.jdbc.Driver");
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/shopping_mart","root","root");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
}
