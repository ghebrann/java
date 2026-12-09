import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan username: ");
        String username = input.nextLine();

        System.out.print("Masukkan password: ");
        String password = input.nextLine();

        User user1 = new User();
        user1.register(username, password);
        user1.notification();

        Admin admin1 = new Admin();
        admin1.register(username, password);
        admin1.notification();

        input.close();
    }
}