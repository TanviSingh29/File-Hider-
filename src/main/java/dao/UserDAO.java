package dao;

import db.MyConnection;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {
//    public static boolean isExists(String email)throws SQLException {
//        Connection connection = MyConnection.getConnection();
//        PreparedStatement ps= connection.prepareStatement("select email from users");
//        ResultSet rs= ps.executeQuery();
//        while(rs.next()){
//            String e= rs.getString(1);
//            if(e.equals(email))
//                return true;
//        }
//        return false;
//    }
//    public static int saveUser(User user)throws SQLException{
//        Connection connection = MyConnection.getConnection();
//        PreparedStatement ps= connection.prepareStatement("insert into users values(default, ?,?) ");
//                ps.setString(1, user.getName());
//                ps.setString(2, user.getEmail());
//        return ps.executeUpdate();
//    }
//}
public static boolean isExists(String email) throws SQLException {
    Connection connection = MyConnection.getConnection();
    String query = "SELECT COUNT(*) FROM users WHERE email = ?";
    PreparedStatement ps = connection.prepareStatement(query);
    ps.setString(1, email);
    ResultSet rs = ps.executeQuery();
    if (rs.next() && rs.getInt(1) > 0) {
        return true;
    }
    return false;
}

    public static int saveUser(User user) {
        try (Connection connection = MyConnection.getConnection()) {
            String query = "INSERT INTO users (name, email) VALUES (?, ?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            return ps.executeUpdate(); // returns 1 if insert successful
        } catch (SQLException e) {
            e.printStackTrace();
            return 0; // return 0 if insert failed
        }
    }
}