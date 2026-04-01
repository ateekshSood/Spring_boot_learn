package com.ateeksh.springbootlearn.services;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MainOrchestrator {

    private final Hardwarechecker hc;
    private final PromptAnalyzer pa;
    private final OllamaModelService oms;

    
    public MainOrchestrator(Hardwarechecker hc , PromptAnalyzer pa , OllamaModelService oms){
        this.hc = hc;
        this.pa = pa;
        this.oms = oms;
    }

    public void testing(){
        int ram = hc.return_ram();
        String type = pa.check_prompt("why we still here just to suffer");
        List<String> model_list = oms.getModelList();

        System.out.println("The ram is " + ram);
        System.out.println("The type of the prompt is " + type);
        System.out.println("The model list it" + model_list);

    }

    public String chosen_model(String prompt){
        return "your mom L";
    }
    
}
