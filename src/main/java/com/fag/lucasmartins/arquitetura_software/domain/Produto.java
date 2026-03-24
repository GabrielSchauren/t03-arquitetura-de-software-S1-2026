package com.fag.lucasmartins.arquitetura_software.domain;

public class Produto {

    private String nome;
    private Double preco;
    private Integer quantidade;
    private Boolean premium;

    public Produto(String nome, Double preco, Integer quantidade, Boolean premium) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.premium = premium;
    }

    public void aplicarRegras() {
        aplicarDescontoAtacado();
        validarPremium();
    }

    private void aplicarDescontoAtacado() {
        if (quantidade != null && quantidade >= 10) {
            preco = preco * 0.9;
        }
    }

    private void validarPremium() {
        if (Boolean.TRUE.equals(premium) && preco < 100) {
            throw new RuntimeException("Produto premium deve ter preço mínimo de 100");
        }
    }
}