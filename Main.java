import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Login login = new Login();

        System.out.println("=======================================");
        System.out.println("      REGISTRATION AND LOGIN SYSTEM    ");
        System.out.println("=======================================");

        System.out.print("Enter your first name: ");
        login.setFirstName(input.nextLine());

        System.out.print("Enter your last name: ");
        login.setLastName(input.nextLine());

        System.out.print("Enter your username: ");
        login.setUserName(input.nextLine());

        System.out.print("Enter your password: ");
        login.setPassword(input.nextLine());

        System.out.print("Enter your South African cell phone number (include international code): ");
        login.setCellPhoneNumber(input.nextLine());

        String registrationResult = login.registerUser();

        System.out.println();
        System.out.println("Registration Results");
        System.out.println("--------------------");
        System.out.println(login.getUserNameMessage());
        System.out.println(login.getPasswordMessage());
        System.out.println(login.getCellPhoneMessage());
        System.out.println(registrationResult);

        if (registrationResult.equals("User has been registered successfully.")) {
            System.out.println();
            System.out.println("Login Section");
            System.out.println("-------------");

            System.out.print("Enter your username to login: ");
            String enteredUserName = input.nextLine();

            System.out.print("Enter your password to login: ");
            String enteredPassword = input.nextLine();

            boolean loginStatus = login.loginUser(enteredUserName, enteredPassword);
            System.out.println(login.returnLoginStatus(loginStatus));
        } else {
            System.out.println("Login cannot continue because registration was unsuccessful.");
        }

        input.close();
    }
}
