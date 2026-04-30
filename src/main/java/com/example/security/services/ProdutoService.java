package com.example.security.services;

import com.example.security.models.ProdutoModel;
import com.example.security.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public List<ProdutoModel> buscarPessoas(){
        return produtoRepository.findAll();
    }

    public ProdutoModel criarProduto(ProdutoModel produtoModel){
        return produtoRepository.save(produtoModel);
    }

    public void deletarProduto(Long id){
        produtoRepository.deleteById(id);
    }

    public ProdutoModel atualizarProduto(ProdutoModel produtoModel, Long id){
        ProdutoModel novoProduto = produtoRepository.findById(id).get();

        novoProduto.setNome(produtoModel.getNome());
        novoProduto.setQuantidade(produtoModel.getQuantidade());
        return produtoRepository.save(novoProduto);
    }
}
