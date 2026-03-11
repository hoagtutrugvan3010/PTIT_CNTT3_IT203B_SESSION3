import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class b4 {
    enum Status { ACTIVE, INACTIVE }

    record User(String username, String email, Status status) {}

    public static void main(String[] args) {
        List<User> users = List.of(
                new User("alice", "alice@gmail.com", Status.ACTIVE),
                new User("bob", "bob@yahoo.com", Status.INACTIVE),
                new User("alice", "alice_new@gmail.com", Status.ACTIVE),
                new User("charlie", "charlie@gmail.com", Status.ACTIVE),
                new User("bob", "bob_new@yahoo.com", Status.ACTIVE)
        );
        List<User> distinctUsers = users.stream()
                .collect(Collectors.toMap(
                        User::username,
                        user -> user,
                        (existing, replacement) -> existing
                ))
                .values()
                .stream()
                .toList();
        System.out.println("Danh sách sau khi loại bỏ trùng lặp:");
        distinctUsers.forEach(System.out::println);
    }
}