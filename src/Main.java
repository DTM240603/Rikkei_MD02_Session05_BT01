import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập địa chỉ email: ");
        String email = sc.nextLine().trim();

        String emailRegex = "[A-Za-z0-9_.]+@[A-Za-z0-9.]+\\.[A-Za-z]{2,6}";

        boolean result = Pattern.matches(emailRegex, email);

        if (result) {
            System.out.println("Email hợp lệ");
        } else {
            System.out.println("Email không hợp lệ");
        }
    }
}