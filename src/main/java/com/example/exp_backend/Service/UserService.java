package com.example.exp_backend.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.exp_backend.Model.UserModel;
import com.example.exp_backend.Repo.UserRepo;
import com.example.exp_backend.Exception.ResourceNotFoundException;

@Service 
public class UserService
{

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // add user-------------------------
    public UserModel addUser(UserModel newUser)
    {
        if(newUser.getPassword() == null || newUser.getPassword().isBlank())
        {
            throw new IllegalArgumentException("Password is required");
        }

        String encodePassword=passwordEncoder.encode(newUser.getPassword());

        newUser.setPassword(encodePassword);

        return userRepo.save(newUser);
    }


    //user list----------------------------
    public List<UserModel> getAllUser()
    {
        return userRepo.findAll();
    }


    //user get by id-----------------------
    public UserModel getUserById(Long id)
    {
        return userRepo.findById(id).orElseThrow
        (() -> new ResourceNotFoundException
            ("User not found with id: " + id)
        );
    }



    //update user-------------------
    public UserModel updateUser(Long id, UserModel updateUser)
    {
        UserModel existingUser=userRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException
            ("User not found with id: " + id) 
        );

        existingUser.setName(updateUser.getName());
        existingUser.setEmail(updateUser.getEmail());

        if(updateUser.getPassword() != null && !updateUser.getPassword().isBlank())
        {
            String encodePassword=passwordEncoder.encode(updateUser.getPassword());
            existingUser.setPassword(encodePassword);   
        }

        existingUser.setProfileImg(updateUser.getProfileImg());

        return userRepo.save(existingUser);
    }


    //delete user------------------
    public String deleteUser(Long id)
    {
        UserModel existingUser=userRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException
            ("User not found with id: " + id) 
        );

        userRepo.delete(existingUser);

        return "User Deleted Successfully";
    }
}