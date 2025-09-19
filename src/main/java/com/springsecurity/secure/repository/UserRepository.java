package com.springsecurity.secure.repository;

import com.springsecurity.secure.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Users, Integer> {

    Users findByUsername(String username);

}
