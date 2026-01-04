import java.sql.*;
class ConnectionProvider
{
    static Connection con=null;
    public static Connection getConnection()
    {
        try{
            class.forName("com.mysql.jdbc.Driver");
            String url="jdbc:mysql:/local:3306/employee";
            String user='root';
            String password=' ';
            con=DriverManager.getConnection(url,user,password);
        }
        catch(exception e)
        {
            e.printStackTrace();
        }
        return con;
    }
}