package com.example.demo;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class FormController {
	@GetMapping("/register")
	public String registerUser(Model model) {
		User user=new User();
		model.addAttribute("user", user);
		
		List<String> listprofession =Arrays.asList("Tester","devolper","DevOps Enginer","other");
		model.addAttribute("list", listprofession);
		return "register-form";
		
	}
	
	@PostMapping("/register/save")
	public String saveUser(Model model, @ModelAttribute("user") User user ) {
		 model.addAttribute("user", user);
		 return "register-success";
		
	}

}
