package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/motoristas")
public class MotoristasController {

    private final MotoristasService service;

    public MotoristasController(MotoristasService service) {
        this.service = service;
    }

    @GetMapping("/habilitados")
    public List<Motorista> getHabilitados() {
        return service.getHabilitados();
    }
}