package dao;

// DAO - DATA ACCESS OBJECT

import db.MyConnection;
import model.User;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {
    public static boolean isExists(String email) throws SQLException {
        Connection connection = MyConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement("SELECT email FROM USER");
        ResultSet rs = ps.executeQuery() ;

        while(rs.next()){
            String e = rs.getString(1) ;
            if(e.equals(email))
                return true ;
        }
        return false ;
    }
    public static int savaUser(User user) throws SQLException{
        Connection connection = MyConnection.getConnection() ;
        PreparedStatement pre = connection.prepareStatement("insert into user value (default, ? , ?)");
        pre.setString(1,user.getName());
        pre.setString(2,user.getEmail());
        return pre.executeUpdate();
    }
}
