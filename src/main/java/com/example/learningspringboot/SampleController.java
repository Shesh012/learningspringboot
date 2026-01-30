package com.example.learningspringboot;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/api/data")
public class SampleController {
    private static final Map<Integer, String> dataMap = new HashMap<>();
    private static int idCounter = 1;
    @PostMapping
    @ResponseBody
    public ResponseEntity<Map<String, Object>> createData(@RequestBody Map<String, String> request) {
        int id = idCounter++;
        String value = "Sample Data " + id;
        dataMap.put(id, value);

        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("value", value);
        response.put("message", "Data created successfully");
        response.put("status","201");
        response.put("error","none");
        response.put("timestamp",String.valueOf(System.currentTimeMillis()));
        response.put("path","/api/data"+id);

        return ResponseEntity.status(201).body(response);
    }
    
}
