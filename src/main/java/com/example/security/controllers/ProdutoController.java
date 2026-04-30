package com.example.security.controllers;

import com.example.security.models.ProdutoModel;
import com.example.security.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public List<ProdutoModel> buscarPessoas(){
        return produtoService.buscarPessoas();
    }

    @PostMapping
    public ProdutoModel criarProduto(@RequestBody ProdutoModel produtoModel){
        return produtoService.criarProduto(produtoModel);
    }
    @DeleteMapping("/{id}")
    public void deletarProduto(Long id){
        produtoService.deletarProduto(id);
    }

    @PostMapping("/{id}")
    public ProdutoModel atualizarProduto(@RequestBody ProdutoModel produtoModel, Long id){
        return produtoService.atualizarProduto(produtoModel, id);
    }
}
