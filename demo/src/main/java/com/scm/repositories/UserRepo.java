package com.scm.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.scm.entities.User;

@Repository
public interface UserRepo extends JpaRepository<User, String> {
    /* working User:- entity and which type of id it have :- String */

    // extra method for Db related operations
    // custom queries methods

    // custom finder methods
    Optional<User> findByEmail(String email); /* findByEmail ki query hame likhane ki jarurat nhi hai
     ,wo JPA kr lega , jab hame field wise data ko find krna hai tab hame likhana hai (findBy) and then field ka naam (email) */

     Optional<User> findByEmailAndPassword(String email, String password);

}
