package com.example.learningspringboot;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BhaluController {
    @GetMapping("/bhalu")
    public String bhaluPage() {
        return "bhalu";
    }
}
