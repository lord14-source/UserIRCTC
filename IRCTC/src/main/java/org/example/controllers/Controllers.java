package org.example.controllers;


import org.example.service.UserSvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rail_yatri")
public class Controllers {

    @Autowired
    private UserSvc userSvc;

    @PostMapping
    public ResponseEntity<String> craeteUser(@RequestBody org.example.entity.UserEntity userEntity){
        return ResponseEntity.status(HttpStatus.CREATED).body(userSvc.createAccount(userEntity));
    }
    @GetMapping("/{id}")
    public ResponseEntity<org.example.entity.UserEntity> getUserData(@PathVariable("id") String id){
        return ResponseEntity.status(HttpStatus.OK).body(userSvc.getUserData(id));
    }
}
