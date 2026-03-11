public class b1 {
    public enum Status {
        ACTIVE, INACTIVE
    }

    public record User(String username, String email, Status status) {}

    public static void main(String[] args) {
        java.util.List<User> users = java.util.List.of(
                new User("alice", "alice@example.com", Status.ACTIVE),
                new User("bob", "bob@example.com", Status.INACTIVE),
                new User("charlie", "charlie@example.com", Status.ACTIVE)
        );

        users.forEach(System.out::println);
    }
}