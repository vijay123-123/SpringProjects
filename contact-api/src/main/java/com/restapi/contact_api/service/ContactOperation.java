package com.restapi.contact_api.service;

import java.util.*;

import com.restapi.contact_api.model.*;

import org.springframework.stereotype.Service;

@Service
public class ContactOperation {
	public Map<String,Contact> contacts = new HashMap<>();
	
	public boolean addContact(Contact c)
	{
		if(contacts.containsKey(c.getMobileNumber())) {
			return false;
		}
		contacts.put(c.getMobileNumber(),c);
		return true;
	}
	
	public List<Boolean> addContact(List<Contact> cont) {
		List<Boolean> result = new ArrayList<>();
		for(Contact c : cont) {
			result.add(addContact(c));
		}
		return result;
	}
	
	public Contact getContactByMobileNumber(String mn)
	{
		return contacts.get(mn);
	}
	
	public List<Contact> getAllContact()
	{
		return new ArrayList<>(contacts.values());
	}
	
	public List<Contact> getContactsByType(String type)
	{
		List<Contact> list = new ArrayList<>();
		for(Contact c : contacts.values()) {
			if(c.getType().equalsIgnoreCase(type)) {
				list.add(c);
			}
		}
		return list;
	}
	
	public Contact updateContact(String mobileNumber,Contact c) {
		if(contacts.containsKey(mobileNumber)) {
			contacts.put(mobileNumber, c);
			return contacts.get(mobileNumber);
		}
		return null;
	}
	
	public List<Contact> checkKeyword(String str) {
		str = str.toLowerCase();
		List<Contact> list = new ArrayList<>();
		for(Contact c : contacts.values()) {
			if(c.info().toLowerCase().contains(str)) {
				list.add(c);
			}
		}
		return list;
	}
	
	public List<Contact> searchByName(String name) {
		List<Contact> list = new ArrayList<>();
		for(Contact c : contacts.values()) {
			if(c.getName().equalsIgnoreCase(name)) {
				list.add(c);
			}
		}
		return list;
	}
	
	public boolean deleteContact(String mobileNumber) {
		if(contacts.containsKey(mobileNumber)) {
			contacts.remove(mobileNumber);
			return true;
		}
		return false;
	}
}
