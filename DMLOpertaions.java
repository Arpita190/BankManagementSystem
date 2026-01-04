import java.awt.*;
import java.io.*
class DMLOperations
{
public void CreateTable() throws IOException
{
try{
BufferedReader br= new BufferedReader(new InputStream Reader(System.in));
Connection con= ConnectionProvider.getConnection("arpita");
System.out.println("Table Name ?");
String tableName =br.readLine();
String query="Create Table" + tableName +"C";
System.out.println("How many fields");
int fields =Integer.parseInt(br.readLine());
String fieldNames=" ";
int total=fields;
System.out.print("Enter Fields name followed by types & properties");
while(fields>0)
{
System.out.print("Fields" + (total----Fields));
fieldNames += br.readLine();
if (fileds ==0)
continues;
fieldNames=",";
}
query = query +FieldNames+")";
System.out.println("Query");
Statement stmt=con.createStatement();
stmt.executeUpdate(query);
System.out.println("Table Created");
con.close();
}catch(Exception e)
{
e.printStackTrace();
}
}}