package com.LearningSpringboot.LearningRestAPIs.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class AddStudentRequestDto {
    @NotBlank(message = "name is not blank")
    @Size(min=3, max=30, message = "name should be of length 3 to 30 character")
    private String name;
    @Email
    @NotBlank(message = "Email is required")
    private  String email;
}
