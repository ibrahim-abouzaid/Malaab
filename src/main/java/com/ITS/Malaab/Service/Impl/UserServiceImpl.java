package com.ITS.Malaab.Service.Impl;

import com.ITS.Malaab.Entity.User;
import com.ITS.Malaab.Repository.UserRepository;
import com.ITS.Malaab.Service.UserService;

import java.util.UUID;

public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User save(User user) {
        if(user.getUser_id()!=null){
            throw new IllegalArgumentException("Id must be null");
        }

        return userRepository.save(user);
    }

    @Override
    public User update(User user, UUID id) {
        return null;
    }

    @Override
    public User getUser(UUID id) {
        return null;
    }

    @Override
    public boolean Delete(UUID id) {
        return false;
    }

}
