package com.example.exp_backend.Repo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.example.exp_backend.Model.UserModel;

public interface UserRepo extends JpaRepository <UserModel, Long>
{
    Optional<UserModel> findByEmail(String email);
}