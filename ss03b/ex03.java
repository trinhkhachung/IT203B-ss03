package ss03b;

import java.util.*;

public class ex03 {
    record User(String username, String email) {
    }
    static class UserRepository {

        List<User> users = List.of(
                new User("alice", "alice@gmail.com"),
                new User("bob", "bob@yahoo.com"),
                new User("charlie", "charlie@gmail.com"));

        public Optional<User> findUserByUsername(String username) {
            return users.stream()
                    .filter(u -> u.username().equals(username))
                    .findFirst();
        }
    }

    public static void main(String[] args) {

        UserRepository repo = new UserRepository();

        Optional<User> user = repo.findUserByUsername("alice");

        // nếu tồn tại
        user.ifPresent(u -> System.out.println("Welcome " + u.username()));

        // nếu không tồn tại
        System.out.println(user.map(u -> "")
                .orElse("Guest login"));
    }
}