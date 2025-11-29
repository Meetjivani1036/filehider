package service;

import dao.UserDAO;
import model.User;

import java.sql.SQLException;

public class UserService {
    public static Integer savaUser(User user){
        try{
            if(UserDAO.isExists(user.getEmail())){
                return 0 ;
            }else{
                return UserDAO.savaUser(user);
            }

        } catch (SQLException e){
            e.printStackTrace();
        }
        return null ;
    }
}
