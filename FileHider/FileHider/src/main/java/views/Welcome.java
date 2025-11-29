package views;

import dao.UserDAO;
import service.OTPgenrate;
import service.SendOTPService;
import model.User;
import service.UserService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.runtime.SwitchBootstraps;
import java.sql.SQLException;
import java.util.Scanner;


public class Welcome {
    public void WelcomeScreen(){
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Welcome to My FileHider app");
        System.out.println("Choose 1 for Login");
        System.out.println("Choose 2 for SignUp");
        System.out.println("Choose 3 for Exit");

        int choice = 0;
        try {
            choice = Integer.parseInt(br.readLine());
        }catch(IOException e){
            e.printStackTrace();
        }

        switch (choice){
            case 1  -> login() ;
            case 2  -> singUp() ;
            case 3  -> System.exit(0);
            default -> System.out.println("Invalide Input");
        }
    }
    Scanner sc = new Scanner(System.in);
    private void login() {
        System.out.println("Enter your registered Email :-");
        String email = sc.nextLine();
        try{
            if(UserDAO.isExists(email)){
                String genOTP = OTPgenrate.getOTP();
                SendOTPService.sendOTP(email,genOTP);
                System.out.println("enter the OTP");
                String otp = sc.nextLine();
                if (otp.equals(genOTP)){
                    new UserView(email);
                    UserView.home() ;
                }else{
                    System.out.println("Wrong OTP");
                }
            }else{
                System.out.println("User not found");
            }
        }catch (SQLException e){
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private void singUp() {
        System.out.println("Enter your Name :-");
        String name = sc.nextLine() ;
        System.out.println("Enter your Email :-");
        String email = sc.nextLine() ;
        String genOTP = OTPgenrate.getOTP();
        SendOTPService.sendOTP(email,genOTP);
        System.out.println("enter the OTP");
        String otp = sc.nextLine();
        if (otp.equals(genOTP)){
            User user = new User(name,email);
            int responce = UserService.savaUser(user) ;
            switch (responce){
                case 0 -> System.out.println("User registered");
                case 1 -> System.out.println("User already exist");
            }
        }else{
            System.out.println("Wrong OTP");
        }



    }
}
