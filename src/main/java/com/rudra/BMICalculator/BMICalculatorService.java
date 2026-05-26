package com.rudra.BMICalculator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.*;
import tools.jackson.databind.node.ObjectNode;

@Service
public class BMICalculatorService {
    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    RestTemplate restTemplate;

    public ObjectNode gbmi(ObjectNode data) {

        try {

            double weightValue = data.get("weight").asDouble();
            double heightValue = data.get("height").asDouble();

            double bmi = weightValue / (heightValue * heightValue);

            String msg = "";

            if (bmi < 18.5) {
                msg = "Underweight";
            } else if (bmi < 25) {
                msg = "Normal weight";
            } else if (bmi < 30) {
                msg = "Overweight";
            } else {
                msg = "Obesity";
            }

            System.out.println(bmi + ", " + msg);

            ObjectNode res = objectMapper.createObjectNode();

            res.put("status", "success");
            res.put("bmi", bmi);
            res.put("msg", msg);

            return res;
        }

        catch (Exception e) {

            ObjectNode err = objectMapper.createObjectNode();

            err.put("status", "failed");
            err.put("error", e.getMessage());

            return err;
        }
    }
}
