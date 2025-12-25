package com.example.PasswordVault;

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

@RestController
@RequestMapping("/password")
public class PasswordController {
	
	@Autowired
	private PasswordService service;
	
	@PostMapping("/add")
	public PasswordEntity insertpassword(@RequestBody PasswordEntity pass) {
		return service.savepassword(pass);
	}
	
	@GetMapping("/all")
	public List<PasswordEntity> getPasswords() {
		return service.getAllPass();
	}
	
	@GetMapping("/id/{id}")
	public PasswordEntity getid(@PathVariable Long id) {
       return service.get(id);
	 
		
	}
	
    @PutMapping("/{id}")
	public PasswordEntity updatepass(@PathVariable Long id, 
                                     @RequestBody PasswordEntity pass) {
		pass.setId(id);
    	return service.update(pass);
	}
	
    @DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		return service.deleteById(id);
		
	}

}

