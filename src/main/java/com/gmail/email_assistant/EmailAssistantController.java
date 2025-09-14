package com.gmail.email_assistant;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@AllArgsConstructor
@CrossOrigin(origins = "*") //To allow request from all ports
public class EmailAssistantController {
    private final EmailAssistantService emailAssistantService;

    @PostMapping("/generate")
    public ResponseEntity<String> generateEmail(@RequestBody EmailRequest emailRequest) {
        String response = emailAssistantService.generateResponse(emailRequest);
        return ResponseEntity.ok(response);
    }
}
