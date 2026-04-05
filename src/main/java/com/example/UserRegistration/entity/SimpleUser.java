package com.example.UserRegistration.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name="users")
public class SimpleUser {
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @NotBlank(message = "Username is required")
    @Size(min = 2, max = 20, message = "Username must between 2 and 20 character")
    private String userName;

    @NotNull(message = "Email is required")
    @Pattern(regexp = ".*[A-Z].*",message = "Password should contain at least 1 uppercase")
    @Pattern(regexp = ".*[a-z].*",message = "Password should contain at least 1 lowercase")
    @Pattern(regexp = ".*\\d.*",message = "Password should contain at least 1 number")
    private String password;

    @Email(message = "Invalid email format")
    @NotNull(message = "Email is required")
    private String email;
}
