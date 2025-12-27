package org.example.repository;


import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<org.example.entity.UserEntity,String> {
}
