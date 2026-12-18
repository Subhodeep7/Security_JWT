package com.Security.JWTDemo.controller;

import com.Security.JWTDemo.util.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class JwtController {
    public JwtUtil jwtUtil;
    @PostMapping("/generate-token")
    public String generateToken(@RequestParam String username, @RequestParam String password){
        if("admin".equals(username) && "admin".equals(password)){
            //generate
            return jwtUtil.generateToken(username);
        }else{
            return "INVALID CREDENTIALS";
        }
    }

    @GetMapping("/")
    public String fundTransfer(@RequestHeader(value = "Authorization",required = false) String authorizationHeader){
        if(authorizationHeader!=null && authorizationHeader.startsWith("Bearer ")){
            String token = authorizationHeader.substring(7);
            if(jwtUtil.validateToken(token)){
                return "This is secure API , token valid";
            }else{
                return "Invalid token";
            }
        }else{
            return "Authorization header is missing";
        }
    }
}
