package users_service.com.infra.users_service.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import users_service.com.infra.users_service.entity.User;
import users_service.com.infra.users_service.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public User findById() {
        return null;
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User register(User user) {
        User newUser = User.builder()
                .firstName(user.getFirstName())
                .build();

        return userRepository.save(newUser);
    }
}
