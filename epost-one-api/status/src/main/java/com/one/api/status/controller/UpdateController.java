package com.one.api.status.controller;

import java.util.Random;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UpdateController {

    public UpdateController() {
    }

    @PostMapping("/update")
    public ResponseEntity<String> update(@RequestBody String body) {
        Random random = new Random();
        int randomNumber = random.nextInt(100);

        if (randomNumber % 2 == 0) {
            // ✅ "Resolve" case (HTTP 200)
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body("{\"status\":\"resolve\",\"message\":\"Update successful\"}");
        } else {
            // ❌ "Reject" case (HTTP 400)
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("{\"status\":\"reject\",\"message\":\"Update failed\"}");
        }
    }
}