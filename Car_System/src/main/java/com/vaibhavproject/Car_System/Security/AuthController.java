package com.vaibhavproject.Car_System.Security;

import com.vaibhavproject.Car_System.model.UserLoginRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserLoginRequest request) {
//        return authService.authenticateUser(request);
        return null;
}
}
