package com.example.java.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class UserDto {

    private String email;
    private String password;
    private String username;
    private String name;
    private String phone;
    private String profilePic;
}
