package com.recipebook.recipebook.controller;

import com.recipebook.recipebook.entity.Recipe;
import com.recipebook.recipebook.repository.RecipeRepository;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/receitas")
public class RecipeController {

    @Autowired
    private RecipeRepository repository;

    // LISTAR RECEITAS
    @GetMapping
    public List<Recipe> listar() {

        List<Recipe> receitas = repository.findAll();

        receitas.sort(
                Comparator.comparing(Recipe::getDataCadastro).reversed()
        );

        return receitas;
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Recipe> buscarPorId(@PathVariable Long id) {

        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CRIAR RECEITA
    @PostMapping
    public ResponseEntity<?> criar(@RequestBody @Valid Recipe recipe) {

        if (repository.existsByNome(recipe.getNome())) {

            return ResponseEntity.badRequest()
                    .body("Já existe uma receita com esse nome");
        }

        Recipe novaReceita = repository.save(recipe);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(novaReceita);
    }

    // EXCLUIR RECEITA
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
