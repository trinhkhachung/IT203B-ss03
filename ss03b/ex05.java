package ss03b;

import java.util.*;

public class ex05 {

    // record User
    record User(String username, String email) {
    }

    public static void main(String[] args) {

        // danh sách users
        List<User> users = List.of(
                new User("alexander", "a@gmail.com"),
                new User("bob", "b@gmail.com"),
                new User("charlotte", "c@gmail.com"),
                new User("Benjamin", "d@gmail.com"),
                new User("anna", "e@gmail.com"),
                new User("michael", "f@gmail.com"));

        // lấy 3 username dài nhất
        users.stream()
                .sorted(Comparator.comparingInt((User u) -> u.username().length()).reversed())
                .limit(3)
                .forEach(u -> System.out.println(u.username()));
    }
}
