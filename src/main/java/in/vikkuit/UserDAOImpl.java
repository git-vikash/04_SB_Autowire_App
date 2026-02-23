package in.vikkuit;

import org.springframework.stereotype.Component;

@Component
public class UserDAOImpl implements UserDAO{

	@Override
	public String saveUser(String name) {
		
		return name;
	}

}
