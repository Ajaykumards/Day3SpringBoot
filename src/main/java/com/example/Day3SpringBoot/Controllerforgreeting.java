package com.example.Day3SpringBoot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controllerforgreeting
{
    private final Servicesforgreeting servicesforgreeting;


    public Controllerforgreeting(Servicesforgreeting servicesforgreeting) {
        this.servicesforgreeting = servicesforgreeting;
    }

    @GetMapping("/greet")
    public String getinfo()
    {
        return  servicesforgreeting.greting();
    }
}
