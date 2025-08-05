package org.example.repository.impl;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.example.model.QUser;
import org.example.model.User;
import org.example.repository.UserCustomRepository;

import javax.persistence.EntityManager;
import java.util.List;

@RequiredArgsConstructor
public class UserCustomRepositoryImpl implements UserCustomRepository {

    private final EntityManager entityManager;
    private final JPAQueryFactory queryFactory;

    @Override
    public List<User> findActiveUsersByAgeRange(int minAge, int maxAge) {
        QUser qUser = QUser.user;
        return queryFactory.selectFrom(qUser)
                .where(qUser.active.eq(true)
                        .and(qUser.age.between(minAge, maxAge)))
                .fetch();
    }

    @Override
    public List<User> searchUsers(String keyword) {
        QUser user = QUser.user;
        BooleanExpression predicate = user.firstName.containsIgnoreCase(keyword)
                .or(user.lastName.containsIgnoreCase(keyword))
                .or(user.email.containsIgnoreCase(keyword));

        return queryFactory.selectFrom(user)
                .where(predicate)
                .fetch();
    }
}
