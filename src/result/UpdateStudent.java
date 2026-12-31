package result;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateStudent {

    public static void main(String[] args) {

        String sql = "UPDATE student1 SET name = ? WHERE roll_number= ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Bittu");
            ps.setInt(2, 102);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student Updated Successfully");
            } else {
                System.out.println("Student Not Found");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}