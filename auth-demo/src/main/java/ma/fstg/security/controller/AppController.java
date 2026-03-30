package ma.fstg.security.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class AppController {

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @GetMapping("/home")
    @ResponseBody
    public String homePage() {
        return "Bienvenue ! Vous êtes bien authentifié.";
    }

    @GetMapping("/member/space")
    @ResponseBody
    public String memberSpace() {
        return "Espace membre - Accès autorisé aux membres et gestionnaires.";
    }

    @GetMapping("/admin/panel")
    @ResponseBody
    public String adminPanel() {
        return "Panneau de gestion - Accès restreint aux gestionnaires uniquement.";
    }
}
