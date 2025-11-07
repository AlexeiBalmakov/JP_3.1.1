package org.example.crud_sb.service;

import org.example.crud_sb.entity.User;

import java.util.List;

public interface UserService {
    List<User> findAll();

    User findById(int id);

    void save(User user);

    void delete(int id);

    void update(User user);
}
