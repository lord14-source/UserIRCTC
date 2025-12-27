package org.example.service;



public interface UserSvc {
    String createAccount(org.example.entity.UserEntity user);
    org.example.entity.UserEntity getUserData(String id);
}
