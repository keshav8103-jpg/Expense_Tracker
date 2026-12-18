
    package com.example.exp_backend.Service;

    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.security.crypto.password.PasswordEncoder;
    import org.springframework.stereotype.Service;

    import com.example.exp_backend.Dto.LoginDto;
    import com.example.exp_backend.Model.UserModel;
    import com.example.exp_backend.Repo.UserRepo;

    @Service
    public class LoginService
    {
        @Autowired
        private UserRepo userRepo;

        @Autowired
        private PasswordEncoder passwordEncoder;

        @Autowired
        private JwtService jwtService;

        public String login(LoginDto loginDto)
        {
            UserModel user = userRepo.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

            if(!passwordEncoder.matches(loginDto.getPassword(), user.getPassword()))
            {
                throw new RuntimeException("Invalid email or password");
            }

            return jwtService.generateToken(user.getEmail());
        }
    }
