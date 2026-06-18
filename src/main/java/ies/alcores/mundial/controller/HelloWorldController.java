package ies.alcores.mundial.controller;
import ies.alcores.mundial.persistence.model.Partido;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HelloWorldController {

    @GetMapping
    public String helloWorld(){
        return "Hola mundo";
    }


}
