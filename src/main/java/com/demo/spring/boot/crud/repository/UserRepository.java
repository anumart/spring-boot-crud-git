package com.demo.spring.boot.crud.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.demo.spring.boot.crud.repository.entity.User;

@Repository
public class UserRepository {
    // list user array
    private List<User> users = new ArrayList<>(
            List.of(new User(1, "John", "john.mclean@examplepetstore.com"),
                    new User(2, "Wick", "wick.mclean@examplepetstore.com"),
                    new User(3, "Mike", "mike.mclean@examplepetstore.com")));

    public List<User> findAll() {
        return users;
    }

    public User findById(Integer id) {
        return users.stream().filter(user -> user.getId().equals(id)).findFirst().orElse(null);
    }

    public User save(User user) {
        user.setId(users.size() + 1);
        users.add(user);
        return user;
    }

    public User update(User user) {
        User existingUser = findById(user.getId());
        if (existingUser != null) {
            existingUser.setName(user.getName());
            existingUser.setEmail(user.getEmail());
            return existingUser;
        }
        return user;
    }

    public void deleteById(Integer id) {
        users.removeIf(user -> user.getId().equals(id));
    }

}
