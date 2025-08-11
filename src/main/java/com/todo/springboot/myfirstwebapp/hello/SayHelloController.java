package com.todo.springboot.myfirstwebapp.hello;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class SayHelloController {
	
	//http://localhost:8080/Say-Hello   url
	
	@ResponseBody    //returns the exact value returned by method to the browser.
	@GetMapping("Say-Hello")
	public String SayHello() {
		return "Hello what are you doing today?";
	}
	
	
	//we can write html code in java 
	//http://localhost:8080/SayHellohtml
	@ResponseBody
	@GetMapping("SayHellohtml")
	public String SayHellohtml() {
		
		StringBuffer sb =new StringBuffer();
		sb.append("<html>");
		sb.append("<head>");
		sb.append("<title>My First Web Page</title>");
		sb.append("</head>");
		sb.append("<body>");
		sb.append("<h1>Welcome to My Website</h1>");
		sb.append("<p>This is a simple HTML page with a title and body content.</p>");
		sb.append("</body>");
		sb.append("</html>");
		return sb.toString();
	}
	

	@GetMapping("Say-Hello-jsp")
	public String SayHellojsp() {
		return "SayHello";
	}

}
