package com.vaibhavproject.Car_System.Service;

import com.vaibhavproject.Car_System.Repository.UserRepositoy;
import com.vaibhavproject.Car_System.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private JWTService jwtService;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    private UserRepositoy userRepositoy;

    public User register(User user){
      return  userRepositoy.save(user);
    }
    public String verify(User users){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                users.getEmail(),users.getPassword()));
            if(authentication.isAuthenticated()){
                System.out.println(users);
                return jwtService.generateToken(users);
        }
        return "Fail";
    }


}
