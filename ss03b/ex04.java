package ss03b;

import java.util.*;
import java.util.stream.Collectors;

public class ex04 {

    // record User
    record User(String username, String email) {
    }

    public static void main(String[] args) {

        // danh sách có trùng username
        List<User> users = List.of(
                new User("alice", "alice@gmail.com"),
                new User("bob", "bob@yahoo.com"),
                new User("alice", "alice2@gmail.com"),
                new User("charlie", "charlie@gmail.com"),
                new User("bob", "bob2@yahoo.com"));

        // loại bỏ trùng username
        List<User> uniqueUsers = new ArrayList<>(
                users.stream()
                        .collect(Collectors.toMap(
                                User::username, // key
                                u -> u, // value
                                (u1, u2) -> u1 // nếu trùng thì giữ user đầu
                        ))
                        .values());

        // in kết quả
        uniqueUsers.forEach(System.out::println);
    }
}