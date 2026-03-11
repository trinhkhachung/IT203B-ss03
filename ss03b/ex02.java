package ss03b;

import java.util.List;

public class ex02 {

    public record User(String username, String email) {
    }

    public static void main(String[] args) {

        List<User> users = List.of(
                new User("alice", "alice@gmail.com"),
                new User("bob", "bob@yahoo.com"),
                new User("charlie", "charlie@gmail.com"));

        // lọc email gmail
        users.stream()
                .filter(user -> user.email().endsWith("@gmail.com"))
                .forEach(user -> System.out.println(user.username()));
    }
}