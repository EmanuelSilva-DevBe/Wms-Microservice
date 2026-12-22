package org.vnx.mspagamentos.wmsmsgerenciadosdeestoque.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;

public class Produto {

        private Long id;
        private String nomeProduto;
        private String sku;
        private BigDecimal precoProduto;
        private String descricaoProduto;
        private Boolean ativo;
        private CategoriaDeProdutos categoria;

        public Produto(Long id, String nomeProduto, BigDecimal precoProduto, String descricaoProduto, Boolean ativo, CategoriaDeProdutos categoria) {
            this.id = id;
            this.nomeProduto = nomeProduto;
            this.precoProduto = precoProduto;
            this.descricaoProduto = descricaoProduto;
            this.ativo = ativo;
            this.categoria = categoria;
        }


    public Long getId() {
        return id;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public String getSku() {
        return sku;
    }

    public BigDecimal getPrecoProduto() {
        return precoProduto;
    }

    public String getDescricaoProduto() {
        return descricaoProduto;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public CategoriaDeProdutos getCategoria() {
        return categoria;
    }




}
