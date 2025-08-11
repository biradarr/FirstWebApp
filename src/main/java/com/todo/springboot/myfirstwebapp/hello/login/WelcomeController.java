package com.todo.springboot.myfirstwebapp.hello.login;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes("name")
public class WelcomeController {

	/*
	 * private AuthenticationService authenticationservice;
	 * 
	 * public WelcomeController(AuthenticationService authenticationservice) {
	 * super(); this.authenticationservice = authenticationservice; }
	 */

	/*
	 * @GetMapping(value = "login") public String gotoLoginPage() { return "login";
	 * }
	 */

	@GetMapping(value = "/")
	public String gotoWelcomePage(ModelMap model) {
		model.put("name", getLoggedInUsername() );
		return "welcome";
	}
	
	private String getLoggedInUsername() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();	
		return authentication.getName();
		}

	/*
	 * @PostMapping(value = "welcome") public String gotowelcomePage(@RequestParam
	 * String name, @RequestParam String password, ModelMap model) {
	 * 
	 * if (authenticationservice.authenticate(name, password)) { model.put("name",
	 * name); model.put("password", password); return "welcome"; }
	 * model.put("ErrorMessage", "Invalid Credentials! Please try again"); return
	 * "login"; }
	 */

	// url : http://localhost:8080/login?name=Govind
//	@GetMapping("login")
//	public String gotoLoginPage(@RequestParam String name, ModelMap model ) {
//		model.put("name", name);
//		return "login";
//	}

}
