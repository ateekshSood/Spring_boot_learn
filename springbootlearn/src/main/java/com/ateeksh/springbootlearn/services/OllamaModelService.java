package com.ateeksh.springbootlearn.services;

import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class OllamaModelService {

    public List<String> getModelList(){

        return List.of("hello" , "yeah");
    }
}
