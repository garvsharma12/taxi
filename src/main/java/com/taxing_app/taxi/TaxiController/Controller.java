package com.taxing_app.taxi.TaxiController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;

@Controller
public class Controller {

    @GetMapping(path = {"","index","home","welcome"})
    public String welcomeView(){
        return "index";
    }
    
}
