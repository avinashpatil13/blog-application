package com.blog.payloads;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class UserDto {

    private Integer id;
    
    @NotEmpty(message = "Please enter the User name")
    @Size(min = 4,max = 15)
	private String name;
	
    @Email(message = "Email is not valid")
    @NotBlank(message = "Email is required")
	private String email;
	
    @Size(min = 6, max = 12, message = "Password must be 6–12 characters")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private String password;
	
    @NotBlank(message = "About cannot be empty")
	private String about;
    

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getAbout() {
		return about;
	}

	public void setAbout(String about) {
		this.about = about;
	}

}
