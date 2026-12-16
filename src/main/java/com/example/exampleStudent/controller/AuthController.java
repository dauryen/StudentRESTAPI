//package com.example.exampleStudent.controller;
//
//import com.example.exampleStudent.dto.RegisterRequestDTO;
//import com.example.exampleStudent.service.AuthService;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Map;
//
//@RestController
//@RequestMapping("/auth")
//public class AuthController {
//
//    private final AuthService authService;
//
//    public AuthController(AuthService authService) {
//        this.authService = authService;
//    }
//
//    @PostMapping("/register")
//    public ResponseEntity<Map<String, String>> register(
//            @RequestBody RegisterRequestDTO request) {
//
//        authService.register(request);
//
//        return ResponseEntity
//                .status(HttpStatus.CREATED)
//                .body(Map.of("message", "User registered successfully"));
//    }
//}



package com.example.exampleStudent.controller;

import com.example.exampleStudent.dto.RegisterRequestDTO;
import com.example.exampleStudent.dto.LoginRequest;
import com.example.exampleStudent.service.AuthService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.exampleStudent.dto.RefreshTokenRequest;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(
            @RequestBody RegisterRequestDTO request) {

        authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of(
                        "message",
                        "User registered successfully"
                ));
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(
            @RequestBody LoginRequest request) {

        Map<String, String> tokens = authService.login(
                request.getUsername(),
                request.getPassword()
        );

        return ResponseEntity.ok(tokens);
    }

    @PostMapping("/refresh")
    public ResponseEntity<Map<String, String>> refresh(
            @RequestBody RefreshTokenRequest request) {

        String newAccessToken = authService.refreshAccessToken(
                request.getRefreshToken()
        );

        return ResponseEntity.ok(
                Map.of("accessToken", newAccessToken)
        );
    }

}
