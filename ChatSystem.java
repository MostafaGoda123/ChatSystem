import java.util.ArrayList;

public class ChatSystem {
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Message> messages = new ArrayList<>();

    public void createUser(String name) {
        users.add(new User(name));
        System.out.println("User created!");
    }

    public User findUser(String name) {
        for (User u : users) {
            if (u.getName().equalsIgnoreCase(name)) return u;
        }
        return null;
    }

    public void sendMessage(String s, String r, String c) {
        User sender = findUser(s);
        User receiver = findUser(r);

        if (sender == null || receiver == null) {
            System.out.println("User not found!");
            return;
        }

        messages.add(new Message(sender, receiver, c));
        System.out.println("Message sent!");
    }

    public void viewMessages(String name) {
        System.out.println(name + " received:");
        for (Message m : messages) {
            if (m.getReceiver().getName().equalsIgnoreCase(name)) {
                System.out.println("From " + m.getSender().getName() + ": " + m.getContent());
            }
        }
    }
}