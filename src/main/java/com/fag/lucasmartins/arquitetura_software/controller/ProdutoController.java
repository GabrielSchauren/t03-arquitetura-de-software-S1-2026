package com.fag.lucasmartins.arquitetura_software.controller;

import com.fag.lucasmartins.arquitetura_software.view.dto.ProdutoDTO;
import com.fag.lucasmartins.arquitetura_software.service.ProdutoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    
    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<String> cadastrarProduto(@RequestBody ProdutoDTO dto) {
        produtoService.criarProduto(dto);
        return ResponseEntity.ok("Produto cadastrado com sucesso!");
    }
}