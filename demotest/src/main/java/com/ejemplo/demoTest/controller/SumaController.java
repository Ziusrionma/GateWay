package com.ejemplo.demoTest.controller;

import com.ejemplo.demoTest.service.SumaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SumaController {

    @Autowired
    private SumaService sumaService;

    // Ejemplo de uso: GET /api/sumar?num1=5&num2=3
    @GetMapping("/sumar")
    public int sumar(@RequestParam int num1, @RequestParam int num2) {
        return sumaService.sumar(num1, num2);
    }
}