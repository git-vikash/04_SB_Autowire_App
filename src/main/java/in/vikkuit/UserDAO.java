package in.vikkuit;

import org.springframework.stereotype.Component;

@Component
public interface UserDAO {
	public String saveUser(String name);

}
