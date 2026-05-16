package com.senai.pabline.recipebookbackend.service;

import com.senai.pabline.recipebookbackend.dto.CreateRecipeRequest;
import com.senai.pabline.recipebookbackend.dto.ListRecipe;
import com.senai.pabline.recipebookbackend.dto.RecipeResponse;
import com.senai.pabline.recipebookbackend.entity.Recipe;
import com.senai.pabline.recipebookbackend.repository.RecipeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RecipeService {
    private final RecipeRepository repository;

    public RecipeService(RecipeRepository repository) {
        this.repository = repository;
    }

    public RecipeResponse CriarReceita(CreateRecipeRequest request) {
        Recipe recipe = new Recipe();
        boolean exiteNome = repository.existsByNomeIgnoreCase(request.getNome());

        if (exiteNome == true) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Nome já existe");
        }

        recipe.setNome(request.getNome());
        recipe.setPorcoes(request.getPorcoes());
        recipe.setCategoria(request.getCategoria());
        recipe.setIngredientes(request.getIngredientes());
        recipe.setDataCadastro(LocalDateTime.now());
        recipe.setModoPreparo(request.getModoPreparo());
        recipe.setTempoPreparo(request.getTempoPreparo());

        repository.save(recipe);
        return new RecipeResponse(recipe.getId(), recipe.getCategoria(),recipe.getDataCadastro(),recipe.getModoPreparo(),recipe.getIngredientes(),recipe.getPorcoes(),recipe.getTempoPreparo(),recipe.getNome());

    }

    public List<ListRecipe> listarReceitas(String nome) {
        List<Recipe> recipes;
        if (nome != null && !nome.isBlank()) {
            recipes = repository.findByNomeContainingIgnoreCaseOrderByDataCadastroDesc(nome);
        } else {
            recipes = repository.findAllByOrderByDataCadastroDesc();
            ;
        }
        return recipes.stream().map(recipe -> new ListRecipe(recipe.getId(), recipe.getNome(), recipe.getTempoPreparo(), recipe.getPorcoes(), recipe.getCategoria())).toList();
    }

    public RecipeResponse ReceitaPorId(Long id) {
        Recipe recipe = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Receita não existe"));
        return new RecipeResponse(recipe.getId(), recipe.getCategoria(),recipe.getDataCadastro(),recipe.getModoPreparo(),recipe.getIngredientes(),recipe.getPorcoes(),recipe.getTempoPreparo(),recipe.getNome());
    }

    public void deletarReceita(Long id){
        Recipe recipe = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Receita não existe"));
        repository.delete(recipe);
    }


}
