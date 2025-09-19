package in.sp.backend;


import com.example.dao.Userdao;
import com.example.dao.DAOImpl;
import com.example.dto.UserDTO;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class Mycon {
    
    private Userdao userdao = new DAOImpl();

    @GetMapping("/registration")
    public String showSignupForm() {
        return "registration"; 
    }

    @PostMapping("/registration")
    public String register(@RequestParam("username") String name,
                           @RequestParam("email") String email,
                           @RequestParam("password") String password,
                           Model model) {
        UserDTO user = new UserDTO();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);

        boolean success = userdao.registerUser(user);

        if (success) {
            model.addAttribute("msg", "Registration successful!");
            return "login";
        } else {
            model.addAttribute("msg", "Registration failed!");
            return "registration";
        }
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; 
    }

    @PostMapping("/login")
    public String login(@RequestParam("email") String email,
                        @RequestParam("password") String password,
                        Model model) {
        UserDTO user = userdao.loginUser(email, password);

        if (user != null) {
            model.addAttribute("name", user.getName());
            return "sucess"; 
        } else {
            model.addAttribute("msg", "Invalid email or password!");
            return "login";
        }
    }
}