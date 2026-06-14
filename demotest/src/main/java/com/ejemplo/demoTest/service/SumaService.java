package com.ejemplo.demoTest.service;

import org.springframework.stereotype.Service;

@Service
public class SumaService {

    public int sumar(int a, int b) {
        return a + b;
    }
}