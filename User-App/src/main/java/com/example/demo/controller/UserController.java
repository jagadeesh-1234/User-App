package com.example.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.User;
import com.example.demo.services.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor

public class UserController {

		private final UserService userService;
		
		@PostMapping("/addNewUser")
		private User addUser(@RequestBody User user) {
			return userService.save(user);
		}
}
