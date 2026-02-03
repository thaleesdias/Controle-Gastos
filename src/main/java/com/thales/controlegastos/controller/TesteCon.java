package com.thales.controlegastos.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/api")
public class TesteCon {

    @GetMapping("/mensagem")
    public Map<String, Object> mensagem() {
        return Map.of(  "texto", "thales",
                "status", "ok",
                "numero", 123);
    }
}
