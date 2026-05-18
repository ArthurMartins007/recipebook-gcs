package com.recipebook.recipebook.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "recipes")
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    @NotBlank(message = "Nome obrigatório")
    @Size(min = 3, message = "Nome deve ter mínimo 3 caracteres")
    private String nome;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Categoria obrigatória")
    private Categoria categoria;

    @Min(value = 1, message = "Tempo mínimo é 1 minuto")
    private Integer tempoPreparo;

    @Min(value = 1, message = "Porções mínimo 1")
    private Integer porcoes;

    @ElementCollection
    @CollectionTable(name = "ingredientes")
    private List<String> ingredientes;

    @NotBlank(message = "Modo de preparo obrigatório")
    @Size(min = 10, message = "Modo de preparo deve ter no mínimo 10 caracteres")
    @Column(columnDefinition = "TEXT")
    private String modoPreparo;

    private LocalDateTime dataCadastro;

    public Recipe() {
    }

    @PrePersist
    public void prePersist() {
        dataCadastro = LocalDateTime.now();
    }

    // GETTERS E SETTERS

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Integer getTempoPreparo() {
        return tempoPreparo;
    }

    public Integer getPorcoes() {
        return porcoes;
    }

    public List<String> getIngredientes() {
        return ingredientes;
    }

    public String getModoPreparo() {
        return modoPreparo;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void setTempoPreparo(Integer tempoPreparo) {
        this.tempoPreparo = tempoPreparo;
    }

    public void setPorcoes(Integer porcoes) {
        this.porcoes = porcoes;
    }

    public void setIngredientes(List<String> ingredientes) {
        this.ingredientes = ingredientes;
    }

    public void setModoPreparo(String modoPreparo) {
        this.modoPreparo = modoPreparo;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}
