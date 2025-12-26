package com.itsqmet.controler;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexControler {
    @GetMapping("/inicio")
    public String home(){
        return "index";
    }
}
