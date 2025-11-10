package br.senac.rj.api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name="livros")
public class Livro {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Long codigo;

    private String titulo;
    private Double preco;
    private String linguas;
    public Livro() {

    }
    public Livro(String titulo, Double preco, String linguas) {
        this.titulo = titulo;
        this.preco = preco;
        this.linguas = linguas;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
    public String getLinguas(){
       return linguas;
    }
    public void setLinguas(String linguas){
        this.linguas= linguas;
    }

}
