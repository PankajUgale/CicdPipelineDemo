package com.example.CicdDemo.models;

import lombok.Data;

import java.util.UUID;
@Data
public class PipelineStatusResponse {
    private String id = UUID.randomUUID().toString();
    private String message;
    private String timestamp = String.valueOf(System.currentTimeMillis());

}
