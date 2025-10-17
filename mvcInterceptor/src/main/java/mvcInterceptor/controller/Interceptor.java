package mvcInterceptor.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Interceptor {

	@RequestMapping("/home")
	public String home() {
		System.out.println("Going to home view");
		return "home";
	}

	@RequestMapping("/welcome")
	public String welcome(@RequestParam("user") String name, Model m) {
		m.addAttribute("name", name);
		System.out.println("Welcome page rendered");
		return "welcome";
	}
}
