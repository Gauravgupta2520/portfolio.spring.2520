package portfolio.com.example.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

//import jakarta.annotation.PostConstruct;

@Controller
public class MyController {

    @Autowired
    private UserRepository userRepository;


    
    @Autowired
    private JavaMailSender mailSender;


  

@GetMapping("/resume")
public String showForm(Model model) {
    model.addAttribute("user", new User());
    return "resume"; // resume.html in templates folder
}



@PostMapping("/submitquery")
public String submitQuery(@ModelAttribute User user, RedirectAttributes redirectAttributes) {
    System.out.println("Received: " + user);
    userRepository.save(user);

    // Send email to the user
    SimpleMailMessage message = new SimpleMailMessage();
    message.setTo(user.getEmail());
    message.setSubject("Query Registered");
    message.setText("Hello " + user.getName() + ",\n\nThanks for your kind interest. Your query has been registered. Gaurav Gupta will get in contact with you.\n\nBest regards,\nGaurav Gupta");
    mailSender.send(message);

    redirectAttributes.addFlashAttribute("message", "Query submitted successfully!");
    return "redirect:/resume"; // Redirect to the resume page after submission
}




    
// @PostConstruct
// public void init() {
//     User user = new User("best@example.com", "Testing insert");
//     userRepository.save(user);
// }

}
