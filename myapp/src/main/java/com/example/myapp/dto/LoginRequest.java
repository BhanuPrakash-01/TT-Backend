package com.example.myapp.dto;

import lombok.Data;

@Data
public class LoginRequest {
    public String email;
    public String password;
}
