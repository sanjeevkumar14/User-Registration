package com.example.UserRegistration.repository;

import com.example.UserRegistration.entity.SimpleUser;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<SimpleUser,Long> {

}
