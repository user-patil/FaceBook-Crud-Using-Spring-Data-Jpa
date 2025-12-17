package com.fb.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fb.entities.Facebook;

@Repository
public interface FbDao extends JpaRepository<Facebook, Integer> {

}
