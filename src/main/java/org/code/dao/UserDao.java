package org.code.dao;

import org.code.entity.User;

import java.util.List;

public interface UserDao {
    void save(User user);

    boolean deleteById(Long id);

    User findById(Long id);

    boolean update(Long id, String firstName, String lastName, String email);

    List<User> findAll();
}
