package com.example.padaria.controllers;

import com.example.padaria.models.PadariaModel;
import com.example.padaria.services.PadariaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/padarias")
public class PadariaController {
    @Autowired
    private PadariaService padariaService;

    @GetMapping
    public ResponseEntity<List<PadariaModel>> findAll(){
        List<PadariaModel> response = padariaService.findAll();
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PadariaModel> findById(@PathVariable Long id){
        PadariaModel response = padariaService.buscarPorId(id);
        return ResponseEntity.ok().body(response);
    }

    @PostMapping
    public ResponseEntity<PadariaModel> criar(@RequestBody PadariaModel padariaModel){
        PadariaModel response = padariaService.criar(padariaModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PadariaModel> atualizar(@PathVariable Long id, @RequestBody PadariaModel padariaModel) {
        PadariaModel response = padariaService.atualizar(padariaModel, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id){
        padariaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
