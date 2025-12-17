package com.fb.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Facebook {

	@Id

	int userId;

	String username;
	String name;
	String email;

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Facebook(int userId, String username, String name, String email) {
		super();
		this.userId = userId;
		this.username = username;
		this.name = name;
		this.email = email;
	}

	public Facebook() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Facebook [userId=" + userId + ", username=" + username + ", name=" + name + ", email=" + email + "]";
	}

}
