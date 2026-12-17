
package com.example.exp_backend.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.exp_backend.Dto.LoginDto;
import com.example.exp_backend.Service.LoginService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/login")
public class LoginController
{
    @Autowired
    private LoginService loginService;

    @PostMapping
    public String login(@Valid @RequestBody LoginDto loginDto)
    {
        return loginService.login(loginDto);
    }
}
