import java.util.List;
import java.util.Optional;

public class b3 {
    enum Status { ACTIVE, INACTIVE }

    record User(String username, String email, Status status) {}

    static class UserRepository {
        private final List<User> users = List.of(
                new User("alice", "alice@gmail.com", Status.ACTIVE),
                new User("bob", "bob@yahoo.com", Status.INACTIVE),
                new User("charlie", "charlie@gmail.com", Status.ACTIVE)
        );

        public Optional<User> findUserByUsername(String username) {
            return users.stream()
                    .filter(u -> u.username().equalsIgnoreCase(username))
                    .findFirst();
        }
    }

    public static void main(String[] args) {
        UserRepository repo = new UserRepository();
        Optional<User> userOpt = repo.findUserByUsername("alice");
        userOpt.ifPresentOrElse(
                user -> System.out.println("Welcome " + user.username()),
                () -> System.out.println("Guest login")
        );
    }
}