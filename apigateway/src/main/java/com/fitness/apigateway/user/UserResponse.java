package com.fitness.apigateway.user;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponse {
    private String Id;
    private String keycloakId;
    private String email;
    private String password;
    private String firstname;
    private String lastname;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
