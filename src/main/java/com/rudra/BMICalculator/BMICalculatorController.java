package com.rudra.BMICalculator;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import tools.jackson.databind.node.ObjectNode;

@RestController
@CrossOrigin(origins = "*")
public class BMICalculatorController {
    @Autowired
    private BMICalculatorService service;

    @PostMapping("/gbmi")
    public ObjectNode gbmi(@RequestBody ObjectNode data) {

        System.out.println(Thread.currentThread().getName()
                + " received request: " + data);

        return service.gbmi(data);
    }
}
