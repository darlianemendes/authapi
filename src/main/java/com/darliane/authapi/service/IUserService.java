package com.darliane.authapi.service;

import com.darliane.authapi.model.User;
import com.darliane.authapi.security.MyToken;

public interface IUserService {

    User addUser(User user);
    User getByUsername(String username);
    public MyToken userLogin(User user);
}
