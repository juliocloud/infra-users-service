package users_service.com.infra.users_service.services;

import users_service.com.infra.users_service.entity.User;

import java.util.List;

public interface UserService {
    User findById();

    List<User> findAll();

    User register(User user);
}
