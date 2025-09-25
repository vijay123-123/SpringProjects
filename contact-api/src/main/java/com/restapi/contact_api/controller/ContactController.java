package com.restapi.contact_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.restapi.contact_api.model.*;
import com.restapi.contact_api.service.*;
import java.util.*;

@CrossOrigin("*")
@RestController
public class ContactController {
	@Autowired
	ContactOperation op;
	
	@PostMapping("/add/contact")
	public boolean addContact(@RequestBody Contact c) {
		return op.addContact(c);
	}
	
	@PostMapping("/add/contacts")
	public List<Boolean> addContacts(@RequestBody List<Contact> c) {
		return op.addContact(c);
	}
	
	@GetMapping("/get/contact/{mobileNumber}")
	public Contact getContact(@PathVariable String mobileNumber) {
		return op.getContactByMobileNumber(mobileNumber);
	}
	
	@GetMapping("/get/all/contacts")
	public List<Contact> getAllContacts() {
		return op.getAllContact();
	}
	
	@PutMapping("updateByNumber/{mobileNumber}")
	public Contact updateContact(@PathVariable String mobileNumber,@RequestBody Contact c) {
		return op.updateContact(mobileNumber,c);
	}
	
	@GetMapping("/get/contact/details/{str}")
	public List<Contact> checkKeyword(@PathVariable String str) {
		return op.checkKeyword(str);
	}
	
	@GetMapping("/get/searchByName/{name}")
	public List<Contact> searchByName(@PathVariable String name) {
		return op.searchByName(name);
	}
	
	@DeleteMapping("/delete/contact/{mobileNumber}")
	public boolean deleteContact(@PathVariable String mobileNumber) {
		return op.deleteContact(mobileNumber);
	}
}
