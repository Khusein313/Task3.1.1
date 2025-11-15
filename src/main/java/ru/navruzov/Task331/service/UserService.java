package ru.navruzov.Task331.service;

import ru.navruzov.Task331.model.User;

import java.util.List;

public interface UserService {
    User findById(Long id);

    List<User> findAll();

    void saveUser(User user);

    void deleteById(Long id);

    void update(User user);
}