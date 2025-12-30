package com.example.arrayoperation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.arrayoperation.entity.ArrayEntity;

public interface ArrayRepo extends JpaRepository<ArrayEntity,Long>{
        
}
