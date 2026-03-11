import java.util.Comparator;
import java.util.List;

public class b5 {
    enum Status { ACTIVE, INACTIVE }

    record User(String username, String email, Status status) {}

    public static void main(String[] args) {
        List<User> users = List.of(
                new User("alexander", "alex@mail.com", Status.ACTIVE),
                new User("bob", "bob@mail.com", Status.ACTIVE),
                new User("charlotte", "char@mail.com", Status.ACTIVE),
                new User("dan", "dan@mail.com", Status.INACTIVE),
                new User("benjamin", "ben@mail.com", Status.ACTIVE),
                new User("elizabeth", "eliz@mail.com", Status.ACTIVE),
                new User("al", "al@mail.com", Status.ACTIVE)
        );
        System.out.println("--- 3 người dùng có username dài nhất ---");
        users.stream()
                .sorted(Comparator.comparingInt((User u) -> u.username().length()).reversed())
                .limit(3)
                .forEach(user -> System.out.println(user.username() + " (" + user.username().length() + " ký tự)"));
    }
}