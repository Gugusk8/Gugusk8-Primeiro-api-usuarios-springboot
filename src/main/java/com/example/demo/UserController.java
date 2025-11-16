package com.example.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    List<User> users = new ArrayList<>(
            Arrays.asList(
                    new User(1, "Ana"),
                    new User(2, "João")
            )
    );

    @GetMapping
    public List<User> getUsers() {
        return users;
    }
    @GetMapping("/{id}")
public User getUserById(@PathVariable Integer id) {
    return users.stream()
            .filter(u -> u.getId().equals(id))
            .findFirst()
            .orElse(null);
}
@PostMapping
public User createUser(@RequestBody User user) {
    users.add(user);
    return user;
}
@PutMapping("/{id}")
public User updateUser(@PathVariable Integer id, @RequestBody User user) {
    for (int i = 0; i < users.size(); i++) {
        if (users.get(i).getId().equals(id)) {
            users.set(i, user);
            return user;
        }
    }
    return null;
}
@DeleteMapping("/{id}")
public String deleteUser(@PathVariable Integer id) {
    users.removeIf(u -> u.getId().equals(id));
    return "Usuário removido!";
}


}
