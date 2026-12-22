package org.vnx.mspagamentos.wmsmsgerenciadosdeestoque.adapter.out.entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.vnx.mspagamentos.wmsmsgerenciadosdeestoque.domain.CategoriaDeProdutos;

import java.math.BigDecimal;

@Entity
@Table(name = "Produtos")
@NoArgsConstructor
@Getter
@Setter
public class ProdutoEntities {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    private String productName;

    @Size(max = 100)
    private String sku;

    @Positive
    @NotNull
    private BigDecimal productPrice;

    @Size(max = 100)
    @ColumnDefault("'Produto sem descrição'")
    private String productDescription;

    @NotNull
    private Boolean active;

    @NotNull
    @Enumerated(EnumType.STRING)
    private CategoriaDeProdutos category;


    public ProdutoEntities(String productName, String sku, BigDecimal productPrice, String productDescripton, Boolean active, CategoriaDeProdutos category) {
        this.productName = this.productName;
        this.sku = sku;
        this.productPrice = this.productPrice;
        this.productDescription = productDescription;
        if (this.active == null) {
            this.active = true;
        }
        this.category = this.category;
    }
}
