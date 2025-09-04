package users_service.com.infra.users_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import users_service.com.infra.users_service.entity.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findById(UUID id);
}
