package com.thc.firstproject.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FirstController {
    @GetMapping("/hi")
    public String niceToMeetYou(Model model) {
        model.addAttribute("name", "그대");
        return "greetings";
    }
    @GetMapping("/bye")
    public String SeeYouAgain(Model model) {
        model.addAttribute("name", "그대");
        return "goodbye";
    }
}
