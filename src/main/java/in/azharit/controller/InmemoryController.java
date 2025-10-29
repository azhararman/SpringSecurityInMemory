package in.azharit.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InmemoryController {
	@GetMapping("/user")
	public String getmsg() {
		String msg="welcome role based user";
		return msg;
	}
	@GetMapping("/admin")
	public String getmsg1() {
		String msg="welcome admin based user";
		return msg;
		
	}
	@GetMapping("/contact")
	public String getContact() {
		String contact="978765453";
		return contact;
	}

}
