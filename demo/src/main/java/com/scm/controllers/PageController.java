package com.scm.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.scm.entities.User;
import com.scm.forms.UserForm;
import com.scm.services.UserService;

@Controller
public class PageController {

    @Autowired
    private UserService userService;
    private User user;

    // home Route
    @RequestMapping("/home")
    public String showPage(Model model) {
        // send data to view
        model.addAttribute("username", "Shreyash");
        model.addAttribute("password", "Shreyash@123");
        model.addAttribute("name", "Qedge Technologies in Hyderabad");
        model.addAttribute("course", "full stack java developer");
        model.addAttribute("link", "https://www.qedgetech.com/");
        return "home";

    }

    // about Route
    @RequestMapping("/about")
    public String aboutPage() {
        System.out.println("about page called");
        return "about";
    }

    // service Route
    @RequestMapping("/service")
    public String servicePage(Model model) {
        model.addAttribute("isLogin", true);
        System.out.println("service page called");
        return "service";
    }

    // contact Route
    @RequestMapping("/contact")
    public String contactPage() {
        System.out.println("contact page called");
        return "contact";
    }

    // login Route
    @RequestMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("username", "Shreyash");
        model.addAttribute("password", "Shreyash@123");
        System.out.println("login page called");
        return new String("login");
    }

    // register Route
    @RequestMapping("/register")
    public String registerPage(Model model) {

        UserForm userForm = new UserForm();
        // userForm.setName("Shreyash");
        // userForm.setAbout("i shreyash how do you doing ");
        model.addAttribute("userForm", userForm);

        System.out.println("register page called");
        return new String("register");
    }

    // do-register
    @RequestMapping(value = "/do-register", method = RequestMethod.POST)
    public String processRequest(@ModelAttribute UserForm userForm) {
        System.out.println(userForm);
        System.out.println("request processing ");

        // fetch data
        // UserForm - class that collect data

        // validate data

        // save to DB
        // userService
        // UserForm --> User (entity) --> save
        // User user = User.builder()
        // .name(userForm.getName())
        // .email(userForm.getEmail())
        // .password(userForm.getPassword())
        // .about(userForm.getAbout())
        // .phoneNumber(userForm.getPhoneNumber())
        // .profilePic("https://i.pinimg.com/736x/60/07/0e/60070ed889df308cbe80253e8c36b3a3.jpg")
        // .build(); // we comment b/c it not able to save our provider

        // this data stored into default constructor
        User user = new User();
        user.setName(userForm.getName());
        user.setEmail(userForm.getEmail());
        user.setPassword(userForm.getPassword());
        user.setAbout(userForm.getAbout());
        user.setPhoneNumber(userForm.getPhoneNumber());
        user.setProfilePic("https://i.pinimg.com/736x/60/07/0e/60070ed889df308cbe80253e8c36b3a3.jpg");

        User saveUser = userService.saveUser(user);
        System.out.println("saved user" + saveUser);

        // message="Registration Successful"
        // redirect login page
        return "redirect:/register";
    }

}