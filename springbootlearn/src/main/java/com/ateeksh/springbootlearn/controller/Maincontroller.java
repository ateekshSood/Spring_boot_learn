package com.ateeksh.springbootlearn.controller;

import com.ateeksh.springbootlearn.services.MainOrchestrator;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Maincontroller {
    
    private final MainOrchestrator mo;

    Maincontroller(MainOrchestrator mo){
        this.mo = mo;
    }

    public record PromptRequest(String prompt) {};

    @PostMapping("/route")
    public String routePrompt(@RequestBody PromptRequest prompt){
        String userprmopt = prompt.prompt();

        mo.testing();

        String chosen_model = mo.chosen_model(userprmopt);

        return "THe chosen model is" + chosen_model;

    }

}
