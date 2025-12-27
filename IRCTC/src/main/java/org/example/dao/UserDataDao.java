package org.example.dao;


import org.example.repository.UserRepo;
import org.example.service.UserSvc;
import org.example.utility.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserDataDao implements UserSvc {

    @Autowired
    private UserRepo userRepo;

    @Override
    public String createAccount(org.example.entity.UserEntity user) {
        user.setUserId(UUID.randomUUID().toString());
        userRepo.save(user);
        return Constants.SUCCESS.getValue();



    }

    @Override
    public org.example.entity.UserEntity getUserData(String id) {







        return userRepo.findById(id).orElseThrow(()->
                new RuntimeException("Id is not present"));

    }
}
