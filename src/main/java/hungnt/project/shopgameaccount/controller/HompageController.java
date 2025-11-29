package hungnt.project.shopgameaccount.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HompageController {
    @GetMapping("/")
    public String homePage(){
        return "home-page";
    }
}
