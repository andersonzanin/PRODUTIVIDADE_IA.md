package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;

@Service
public class MotoristasService {

    public List<Motorista> getHabilitados() {
        return getMotoristasDaEmpresa().stream()
            .filter(Motorista::isCnhAtiva)
            .sorted(Comparator.comparingInt(Motorista::getAnosEmpresa))
            .toList();
    }

    // Dados mockados para teste
    private List<Motorista> getMotoristasDaEmpresa() {
        return List.of(
            new Motorista("Carlos", true, 5),
            new Motorista("Ana",    false, 8),
            new Motorista("Pedro",  true, 2),
            new Motorista("Maria",  true, 10)
        );
    }
}