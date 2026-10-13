package com.ecommerce.user.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdatePasswordRequest {

	@NotBlank(message = "Old Password is required")
	@Size(min = 8, message = "Password minimun length is 8")
	private String oldPassword;
	
	@NotBlank(message = "New Password is required")
	@Size(min = 8, message = "Password minimun length is 8")
	private String newPassword;
}
