package in.sp.loginentity;

import in.sp.entity.Userino;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Userlogin { 

    private final List<Userino> users = new ArrayList<>();

    public Userlogin() {
        // Hardcoded users
    	users.add(new Userino("john", "john@example.com", "password123"));
        users.add(new Userino("alice", "alice@example.com", "alicepass"));
        users.add(new Userino("bob", "bob@example.com", "bobpass"));
    }

    public void addUser(Userino user) {
        users.add(user);
    }

    public Userino findByUsername(String username) {
        return users.stream()
        		 .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst()
                .orElse(null);
    }
    
    public Userino findByEmail(String email) {
        return users.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }

    public List<Userino> getAllUsers() {
        return users;
    }
}