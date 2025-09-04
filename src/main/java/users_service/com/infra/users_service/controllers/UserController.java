package users_service.com.infra.users_service.controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import users_service.com.infra.users_service.entity.User;
import users_service.com.infra.users_service.services.UserService;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/user")
@AllArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("register")
    private ResponseEntity<User> register(@RequestBody User user){
        userService.register(user);
        return new ResponseEntity<User>(HttpStatus.CREATED);
    }
}
