package com.scm.services;

import java.util.List;
import java.util.Optional;

import com.scm.entities.User;

public interface UserService {

    User saveUser(User user);

    // User getUserByUserId(String userId);
    Optional<User> getUserByUserId(String userId);/*
      Optional is a container object which may or may not contain a non-null value.
       by using Optional, we can avoid null pointer exceptions and handle the absence of a value more gracefully.

    */

    Optional<User> updateUser(User user);

    void deleteUserById(String userId);

    boolean isUserExistById(String userId);

    boolean isUserExistByEmail(String email);
   
    List<User> getAllUsers();

    // add more methods as per your requirement

}
