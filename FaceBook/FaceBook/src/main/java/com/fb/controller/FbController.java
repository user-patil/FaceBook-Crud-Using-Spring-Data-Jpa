package com.fb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fb.entities.Facebook;
import com.fb.service.FbService;

@RestController
@RequestMapping("/fb")
public class FbController {

	@Autowired
	FbService fs;

	@PostMapping("/insertData")
	public Facebook insertData(@RequestBody Facebook f) {

		return fs.insertData(f);
	}

	@GetMapping("/getAll")
	public List<Facebook> getAll() {
		return fs.getAll();
	}

	@GetMapping("/getSingleData/{id}")
	public Facebook getSingleData(@PathVariable int id) {
		return fs.getSingleData(id);
	}

	@PutMapping("/updateData/{id}")
	public Facebook updateData(@RequestBody Facebook fb, @PathVariable int id) {
		return fs.updateData(fb, id);
	}

	@DeleteMapping("/deleteData/{id}")
	public String deleteData(@PathVariable int id) {
		return fs.deleteData(id);

	}
}