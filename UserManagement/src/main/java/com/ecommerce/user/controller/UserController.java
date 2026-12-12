package com.ecommerce.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.user.dao.UserRepository;
import com.ecommerce.user.dto.request.UpdateOwnProfileRequest;
import com.ecommerce.user.dto.request.UpdatePasswordRequest;
import com.ecommerce.user.dto.request.UserCreateRequest;
import com.ecommerce.user.dto.request.UserRoleStatusUpdateRequest;
import com.ecommerce.user.dto.request.UserStatusUpdateRequest;
import com.ecommerce.user.dto.request.UserUpdateRequest;
import com.ecommerce.user.dto.response.UserResponse;
import com.ecommerce.user.enums.AccountStatus;
import com.ecommerce.user.enums.Role;
import com.ecommerce.user.service.UserService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	UserService userService;
	
	@PostMapping
	public UserResponse saveUser(@Valid @RequestBody UserCreateRequest userCreateRequest ) {
		return userService.save(userCreateRequest);
		
	}
	
	@GetMapping
	public List<UserResponse> getAllUsers(){
		return userService.getAllUsers();
		
	}

	@GetMapping("/{userId}")
	public UserResponse getUserById(@PathVariable long userId) {
		
		return userService.getUserById(userId);	
	}
	
	@PutMapping("/{userId}")
	public UserResponse updateUserById(@PathVariable long userId,@Valid @RequestBody UserUpdateRequest userUpdateRequest ) {
		return userService.updateUserById(userId,userUpdateRequest);	
	}
	
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("/{userId}")
	public void deleteUser(@PathVariable long userId) {
		userService.deleteUserById(userId);
	}
	
	@PutMapping("/{userId}/role-status")
	public UserResponse updateUserRoleStatusById(@PathVariable long userId, @Valid @RequestBody UserRoleStatusUpdateRequest request) {
		return userService.updateUserRoleStatusById(userId,request);
		
	}
	
	@GetMapping("/me")
	public UserResponse getSelfUser() {
		return userService.getSelfUser();	
	}
	
	@PutMapping("/me")
	public UserResponse updateOwnProfile(@Valid @RequestBody UpdateOwnProfileRequest ownProfileRequest) {
		return userService.updateOwnProfile(ownProfileRequest);
		
	}
	
	@PutMapping("/me/password")
	public  UserResponse changeOwnPassword(@Valid @RequestBody UpdatePasswordRequest updatePasswordRequest) {
		return userService.changeOwnPassword(updatePasswordRequest);
		
	}
	
	@PatchMapping("/{userId}/status")
	public UserResponse updateUserStatusById(@PathVariable long userId, @Valid @RequestBody UserStatusUpdateRequest request) {
		return userService.updateUserStatusById(userId, request);
		
	}
	
	@GetMapping("/search")
	public List<UserResponse> getUsersByFilters(@RequestParam(required = false) String email, 
												@RequestParam(required = false) String role,
												@RequestParam(required = false) String accountStatus ){
		
		return userService.getUsersByFilters(email,role,accountStatus);
		
	}

	
}
