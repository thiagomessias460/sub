package com.example.padaria.services;

import com.example.padaria.models.PadariaModel;
import com.example.padaria.repositories.PadariaRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class PadariaService {
    @Autowired
    private PadariaRepository padariaRepository;

    public List<PadariaModel> findAll() {
        return padariaRepository.findAll();
    }

    public PadariaModel buscarPorId(Long id) {
        return padariaRepository.findById(id).get();
    }

    public PadariaModel criar(PadariaModel padariaModel) {
        return padariaRepository.save(padariaModel);
    }

    public void deletar(Long id) {
        padariaRepository.deleteById(id);
    }

    public PadariaModel atualizar(PadariaModel padariaNew, Long id) {
        PadariaModel padariaModel = padariaRepository.findById(id).get();
        PadariaModel.setNome(padariaNew.getNome());
        PadariaModel.setEndereco(padariaNew.getEndereco());


        return padariaRepository.save(padariaModel);
    }
}