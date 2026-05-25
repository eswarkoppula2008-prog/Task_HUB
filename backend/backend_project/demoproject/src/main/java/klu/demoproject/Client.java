package klu.demoproject;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class Client {	
	@GetMapping("/")
	
 public String display() {
	return "Welcome for display()";
	  }
	
	@GetMapping("/Name")
	
	public String display1() {
		
		return "Eswar()";
		
	}
	
	
}
	

	
	
