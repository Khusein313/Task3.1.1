package ru.navruzov.Task331.dao;

import ru.navruzov.Task331.model.User;

import java.util.List;

public interface UserDao {
    User findById(Long id);

    List<User> findAll();

    void saveUser(User user);

    void deleteById(Long id);

    void update(User user);
}