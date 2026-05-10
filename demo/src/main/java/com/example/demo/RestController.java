package com.example.demo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@org.springframework.web.bind.annotation.RestController
public class RestController {
    private String username = "admin";
    private String password = "password";

@PostMapping("/auth/login")
// RequestBody tells Spring to read JSON from the HTTP body
// LoginRequest is the shape of that JSON
public String userLogin(@RequestBody LoginRequest loginRequest){
    if( this.username.equals(loginRequest.username()) && this.password.equals(loginRequest.password())){
       return TokenCreator.createToken(loginRequest.username()); // return JWT Token.
    }else{
        return null;
    }
    }
    // Record allows you to create immutable Data objects.
    // Automatically creates consturctors, getters, setters, etc.
    public record LoginRequest(String username, String password) {}


    
}


