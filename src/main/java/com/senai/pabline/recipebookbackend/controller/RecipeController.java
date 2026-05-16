package com.senai.pabline.recipebookbackend.controller;

import com.senai.pabline.recipebookbackend.dto.CreateRecipeRequest;
import com.senai.pabline.recipebookbackend.dto.ListRecipe;
import com.senai.pabline.recipebookbackend.dto.RecipeResponse;
import com.senai.pabline.recipebookbackend.service.RecipeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/receitas")
public class RecipeController {
    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @PostMapping
    public ResponseEntity<RecipeResponse> criarReceita(@Valid @RequestBody CreateRecipeRequest createRecipeRequest){
        RecipeResponse recipeResponse= recipeService.CriarReceita(createRecipeRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(recipeResponse);
    }

    @GetMapping
    public ResponseEntity<List<ListRecipe>> listarReceitas(@RequestParam(required = false) String nome){
        List<ListRecipe> recipes= recipeService.listarReceitas(nome);
        return ResponseEntity.status(HttpStatus.OK).body(recipes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecipeResponse> receitaPorId (@PathVariable Long id){
        RecipeResponse recipeResponse= recipeService.ReceitaPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(recipeResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePorId (@PathVariable Long id){
      recipeService.deletarReceita(id);
      return ResponseEntity.noContent().build();
    }
}
