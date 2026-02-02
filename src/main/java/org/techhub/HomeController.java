package org.techhub;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class HomeController {
	
	@RequestMapping("/")
	
	public String homepage() {
		return "index"; //index.jsp
	}
	
	@RequestMapping("/welcome")
	
	public String welcomePage() {
		return "welcome"; //welcome.jsp
		
	}


}
