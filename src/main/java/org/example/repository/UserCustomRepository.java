package org.example.repository;

import org.example.model.User;

import java.util.List;

public interface UserCustomRepository {

    List<User> findActiveUsersByAgeRange(int minAge, int maxAge);

    List<User> searchUsers(String keyword);
}
