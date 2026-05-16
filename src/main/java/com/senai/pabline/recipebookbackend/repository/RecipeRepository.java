package com.senai.pabline.recipebookbackend.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.senai.pabline.recipebookbackend.entity.Recipe;

import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe,Long>  {
    List<Recipe> findAllByOrderByDataCadastroDesc();

    List<Recipe> findByNomeContainingIgnoreCaseOrderByDataCadastroDesc(String nome);

    boolean existsByNomeIgnoreCase(String nome);

}
