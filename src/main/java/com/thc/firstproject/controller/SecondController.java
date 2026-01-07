package com.thc.firstproject.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SecondController {
    String[] quotes = {
            "나는 바보다",
            "우리는 천재다",
            "나는 아직도 배고프다"
    };

    @GetMapping("/random-quote")
    public String randomQuote(Model model) {
        model.addAttribute("quote", quotes[(int) (Math.random() * quotes.length)]);
        return "quote";
    }
}
