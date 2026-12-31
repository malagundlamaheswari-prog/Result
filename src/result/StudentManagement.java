package result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
public class StudentManagement {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student RollNumber: ");
		int roll_number=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Student Name: ");
		String name=sc.nextLine();
		System.out.println("Enter Marks: ");
		int marks=sc.nextInt();
		sc.nextLine();
		String sql="INSERT INTO student1 "
				+ "(roll_number, name, marks) "
				+ "VALUES (?, ?, ?)";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ps.setInt(1, roll_number);
			ps.setString(2, name);
			ps.setInt(3, marks);
		    int result=ps.executeUpdate();
			if(result>0) {
				System.out.println("Student Inserted Successfully");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		sc.close();
	}
}