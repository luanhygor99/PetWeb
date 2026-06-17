package br.com.petweb.petweb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Veterinario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idVeterinario;

    @Column(nullable = false, length = 40)
    private String nomeVeterinario;

    @Column(nullable = false, length = 40)
    private String cpfVeterinario;

    @Column(nullable = false, length = 11)
    private String telefoneVeterinario;

    @Column(nullable = false, length = 11)
    private String crmvVeterinario;

    @Column(nullable = false, length = 40)
    private Integer loginUsuario;

    @Column(nullable = false)
    private String especialidadeVeterinario;


}
