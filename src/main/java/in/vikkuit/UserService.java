package in.vikkuit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserService {
	@Autowired
	private EmailService mail;
	@Autowired
	private UserDAO user;
	
	//@Autowired
	public void setMail(EmailService mail) {
		this.mail = mail;
	}
	
	public String registerUser(String name, String email) {
		String userMail=mail.userMail(email);
		String userName=user.saveUser(name);
		return userName+"-"+userMail;
	}


}
