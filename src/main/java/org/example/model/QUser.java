package org.example.model;

import com.querydsl.core.types.Path;
import com.querydsl.core.types.PathMetadata;
import com.querydsl.core.types.dsl.BooleanPath;
import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.core.types.dsl.NumberPath;
import com.querydsl.core.types.dsl.StringPath;

import java.io.Serializable;

import static com.querydsl.core.types.PathMetadataFactory.forVariable;

public class QUser extends EntityPathBase<User> implements Serializable {

    public static final QUser user = new QUser("user");

    public final StringPath firstName = createString("firstName");
    public final StringPath lastName = createString("lastName");
    public final StringPath email = createString("email");
    public final NumberPath<Integer> age = createNumber("age", Integer.class);
    public final BooleanPath active = createBoolean("active");

    public QUser(String variable) {
        super(User.class, forVariable(variable));
    }

    public QUser(Path<? extends User> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUser(PathMetadata metadata) {
        super(User.class, metadata);
    }
}
