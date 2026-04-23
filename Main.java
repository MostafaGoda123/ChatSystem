import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ChatSystem system = new ChatSystem();

        while (true) {
            System.out.println("\n1. Create User");
            System.out.println("2. Send Message");
            System.out.println("3. View Messages");
            System.out.println("4. Exit");

            int ch = in.nextInt();
            in.nextLine();

            if (ch == 1) {
                System.out.print("Name: ");
                system.createUser(in.nextLine());

            } else if (ch == 2) {
                System.out.print("Sender: ");
                String s = in.nextLine();
                System.out.print("Receiver: ");
                String r = in.nextLine();
                System.out.print("Message: ");
                String m = in.nextLine();
                system.sendMessage(s, r, m);

            } else if (ch == 3) {
                System.out.print("User: ");
                system.viewMessages(in.nextLine());

            } else if (ch == 4) {
                break;
            }
        }
    }
}