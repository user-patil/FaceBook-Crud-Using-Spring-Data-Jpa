package com.fb.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fb.dao.FbDao;
import com.fb.entities.Facebook;

@Service
public class FbService {

	@Autowired
	FbDao dao;

	public Facebook insertData(Facebook f) {

		return dao.save(f);
	}

	public List<Facebook> getAll() {

		return dao.findAll();

	}

	public Facebook getSingleData(int id) {

		return dao.getById(id);

	}

	public Facebook updateData(Facebook fb, int id) {
		Optional<Facebook> optionaluser = dao.findById(id);

		if (optionaluser.isPresent()) {
			Facebook fbk = optionaluser.get();
			fbk.setName(fb.getName());
			fbk.setEmail(fb.getEmail());
			fbk.setUsername(fb.getUsername());
			return dao.save(fbk);
		} else {
			throw new RuntimeException("User not found");
		}

	}

	public String deleteData(int id) {
		Optional<Facebook> optionaluser1 = dao.findById(id);

		if (optionaluser1.isPresent()) {

			dao.deleteById(id);

		} else {
			return "id not found";
		}
		return "data deleted";
	}

}
