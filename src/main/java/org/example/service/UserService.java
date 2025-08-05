package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.model.QUser;
import org.example.model.User;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<User> findActiveAdults() {
        return userRepository.findActiveUsersByAgeRange(18, 65);
    }

    public List<User> search(String keyword) {
        return userRepository.searchUsers(keyword);
    }

    // Using QuerydslPredicateExecutor
    public List<User> findByName(String firstName, String lastName) {
        QUser user = QUser.user;
        return (List<User>) userRepository.findAll(
                user.firstName.eq(firstName)
                        .and(user.lastName.eq(lastName))
        );
    }
}
