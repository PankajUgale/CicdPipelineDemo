package com.example.CicdDemo.Controller;

import com.example.CicdDemo.models.PipelineStatusResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PipelineController {
    @GetMapping("/status")
    public ResponseEntity<?> status() {
        PipelineStatusResponse response = new PipelineStatusResponse();
        response.setMessage("StepUp Pipeline is running");
        return ResponseEntity.ok(response);
    }
}
