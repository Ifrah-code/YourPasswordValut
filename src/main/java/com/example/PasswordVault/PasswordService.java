package com.example.PasswordVault;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class PasswordService {
	
	@Autowired
	private PasswordRepository repository;
	
	public  PasswordEntity savepassword(PasswordEntity pass) {
		return repository.save(pass);
	}
	
	public List<PasswordEntity> getAllPass(){
		return repository.findAll();
	}
	
	public PasswordEntity get(Long id) {
		return repository.findById(id).orElse(null);
	}
	
	public PasswordEntity update(PasswordEntity pass) {
		PasswordEntity entity = repository.findById(pass.getId()).orElse(pass);
		
		if(entity!=null) {
			entity.setPassword(pass.getPassword());
			entity.setSiteName(pass.getSiteName());
			entity.setUsername(pass.getUsername());
			
			return repository.save(entity);
		}
		return null;
	}
	
	public String deleteById(Long id) {
	  repository.deleteById(id);
	  return "Details Deleted sucessfully";
		
	}
}
