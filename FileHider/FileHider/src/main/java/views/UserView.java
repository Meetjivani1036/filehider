package views;

import dao.DataDAO;
import model.Data;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class UserView {
    private static String email ;
    UserView(String email){
        this.email = email ;
    }
    public static void home() throws SQLException, IOException {
        do {
            System.out.println("Welcome " +email);
            System.out.println("Click 1 to show hide files");
            System.out.println("Click 2 to hide a new file");
            System.out.println("Click 3 to unhide a file");
            System.out.println("Click 0 to exit");
            Scanner sc = new Scanner(System.in) ;
            int ch = Integer.parseInt(sc.nextLine()) ;

            switch (ch){
                case 0  -> {System.exit(0);}
                case 1  -> {

                    try {
                        List<Data> files= DataDAO.getAllFiles(email);
                        System.out.println("ID - File Name");
                        for (Data file : files) {
                            System.out.println(file.getId() + " - " + file.getFileName());
                        }
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
                case 2  ->{
                    System.out.println("Enter the file path :-");
                    String path = sc.nextLine() ;
                    File f = new File(path) ;
                    Data file = new Data(0,f.getName(),path,email) ;
                    try {
                        DataDAO.hideFile(file) ;
                    } catch (SQLException e) {
                        e.printStackTrace();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                case 3  -> {
                    List<Data> files = null;
                    try {
                        files = DataDAO.getAllFiles(email);
                        System.out.println("ID - File Name");
                        for (Data file : files) {
                            System.out.println(file.getId() + " - " + file.getFileName());
                        }
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    System.out.println("Choose a ID to unhide the file");
                    int id = Integer.parseInt(sc.nextLine());
                    boolean isValidID = false;
                    for (Data file : files) {
                        if(file.getId() == id ){
                            isValidID = true ;
                            break ;
                        }
                    }
                    if(isValidID){
                        DataDAO.unhide(id);
                    }else{
                        System.out.println("ID id invalid");
                    }
                }
                default -> System.out.println("Invalid Click");
            }
        }while(true) ;
    }
}
