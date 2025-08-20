package com.vaibhavproject.Car_System.Controller;

import com.sun.net.httpserver.Authenticator;
import com.vaibhavproject.Car_System.Repository.UserRepositoy;
import com.vaibhavproject.Car_System.Service.UserService;
import com.vaibhavproject.Car_System.model.User;
import com.vaibhavproject.Car_System.model.UserLoginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@CrossOrigin("http://localhost:5173")
public class UserController {

    @Autowired
    private UserRepositoy userRepository;

    @Autowired
    private UserService userService;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        return userService.verify(user);
    }

    @GetMapping("/usersDB")
    List<User> getAllUser() {
        return userRepository.findAll();
    }

        @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User newUser) {
            User existingUser = userRepository.findByEmail(newUser.getEmail());
//            if (existingUser != null) {
//                return ResponseEntity.status(HttpStatus.CONFLICT)
//                        .body("User with this email already exists");
//            }
        newUser.setPassword(encoder.encode(newUser.getPassword()));
        return ResponseEntity.ok(userRepository.save(newUser));
    }


    @PostMapping("/loginuser")
    public String loginUser(@RequestBody UserLoginRequest userLoginRequest){
        User user = userRepository.findByEmail(userLoginRequest.getEmail());

        if (user==null){
            System.out.println("Email not fund");
            return "Email not found";

        }
        if(!user.getPassword().equals(userLoginRequest.getPassword())){
            System.out.println("Invalid User");
            return "Invalid user";
        }
        return "Login successfully";
    }


}