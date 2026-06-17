package br.com.petweb.petweb.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ItemDoPedido {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idItem;

    //Relacionamento com Produto
    @ManyToOne
    @JoinColumn(name = "idProduto_fk")
    private Produto produto;

    private Integer quantidade;

    private Double preco;

    private Double subtotal;

    //Metodo calcular subtotal
    public Double calcularSubtotal(){
        return quantidade * preco;
    }

    //Metodo para atualizar subtotal
    public void atualizarSubtotal(){
        this.subtotal = calcularSubtotal();
    }
}
