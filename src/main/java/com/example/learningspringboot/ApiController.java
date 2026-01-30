package com.example.learningspringboot;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {
    @GetMapping("/users/{id}")
    public ResponseEntity<Map<String, String>> getUserById(@PathVariable("id") Long id) {
        Map<String, String> response = new HashMap<>();
        response.put("id", id.toString());
        response.put("name", "user" + id);
        response.put("email", "user" + id + "@example.com");
        response.put("message", "User details fetched successfully");
        response.put("status","200");
        response.put("error","none");
        response.put("timestamp",String.valueOf(System.currentTimeMillis()));
        response.put("path","/api/users/"+id);
        return ResponseEntity.ok(response);
    }
}