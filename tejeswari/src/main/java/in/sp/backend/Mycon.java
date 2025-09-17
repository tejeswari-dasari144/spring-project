package in.sp.backend;

import in.sp.entity.Userino;
import in.sp.loginentity.Userlogin;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@org.springframework.stereotype.Controller
public class Mycon {

    @Autowired
    private Userlogin userService;

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/register")
    public String showRegistrationForm() {
        return "registration";
    }

    @PostMapping("/register")
    public String register(@RequestParam String name,
                           @RequestParam String email,
                           @RequestParam String password,
                           Model model) {

        if (userService.findByEmail(email) != null) {
            model.addAttribute("error", "Email already registered!");
            return "registration";
        }

        userService.addUser(new Userino(name, email, password));
        model.addAttribute("message", "Registration successful! Please login.");
        return "login";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        Userino user = userService.findByEmail(email);

        if (user == null || !user.getPassword().equals(password)) {
            model.addAttribute("error", "Invalid email or password!");
            return "login";
        }

        session.setAttribute("loggedInUser", user);
        return "redirect:/profile";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        Userino loggedInUser = (Userino) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", loggedInUser);
        model.addAttribute("users", userService.getAllUsers());
        return "welcome";
    }
}