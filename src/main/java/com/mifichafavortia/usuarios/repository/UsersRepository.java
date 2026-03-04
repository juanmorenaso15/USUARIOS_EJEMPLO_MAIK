package com.mifichafavortia.usuarios.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mifichafavortia.usuarios.entity.Users;

@Repository
public interface UsersRepository  extends JpaRepository<Users, Long> {

}