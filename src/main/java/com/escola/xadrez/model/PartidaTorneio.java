package com.escola.xadrez.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "partida_torneio")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PartidaTorneio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull(message = "o numero da mesa é obrigatorio")
    @Min(value = 1 ,message = "A messa deve ser maior que zero")

    @Column(name = "mesa_numero", nullable = false)
    private Integer mesaNumero;

    @NotBlank(message = "O jogador das brancas é obrigatorio")
    @Size(max = 100)
    @Column(name = "jogador_brancas", nullable = false, length = 100)
    private String jogadorBrancas;

    @NotBlank(message = "o jogador das negras é obrigatorio")
    @Size(max = 100)
    @Column(name = "jogador_negras", nullable = false, length = 100)
    private String jogadorNegras;

    @Column(name = "vencedor", nullable = false, length = 20)
    private String vencedor;

    @Min(value = 0,message = "o tempo não pode ser negativo")
    @Column(name = "tempo_gasto_minutos")
    private Integer tempoGastoMinutos;

    @Column(name = "finalizada", nullable = false)
    private Boolean finalizada;


}