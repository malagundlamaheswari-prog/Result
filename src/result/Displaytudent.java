package result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Displaytudent {
	
				public static void main(String[] args) {
					String sql="SELECT * FROM student1";
					try(Connection con=DBConnection.getConnection();
							PreparedStatement ps=con.prepareStatement(sql);
							ResultSet rs=ps.executeQuery()){
						while(rs.next()) {
							System.out.println("ROLL_NUMBER: "+
						rs.getInt("roll_number"));
							System.out.println("Name: "+
						rs.getString("name"));
							System.out.println("MARKS: "+
						rs.getString("marks"));
							
							
							System.out.println("-----------------------------------");
							
						}
					}catch(SQLException e) {
						e.printStackTrace();
					}
				}
	}