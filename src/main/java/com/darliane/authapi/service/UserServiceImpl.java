package com.darliane.authapi.service;

import com.darliane.authapi.model.User;
import com.darliane.authapi.repositories.UserRepository;
import com.darliane.authapi.security.MyToken;
import com.darliane.authapi.security.TokenUtil;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class UserServiceImpl implements IUserService{

    private UserRepository repository;

    public UserServiceImpl(UserRepository repository) {
        super();
        this.repository = repository;
    }

    @Override
    public User addUser(User user) {
        // TODO Auto-generated method stub
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        user.setPassword(encoder.encode(user.getPassword()));
        return repository.save(user);
    }

    @Override
    public User getByUsername(String username) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public MyToken userLogin(User user) {
        // TODO Auto-generated method stub

        User storedUser = repository.findByUsername(user.getUsername()).orElseThrow(()->new RuntimeException("User not found!"));

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        if (encoder.matches(user.getPassword(), storedUser.getPassword())) {
            return TokenUtil.encode(storedUser);
        }
        throw new RuntimeException("Unauthorized user");
    }

}
