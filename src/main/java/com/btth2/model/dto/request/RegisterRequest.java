package com.btth2.model.dto.request;

import lombok.Data;

@Data
public class RegisterRequest {
    private String phone;
    private String password;
    private String email;
    private String role; // Mặc định truyền: "ROLE_USER"
}
