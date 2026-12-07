package br.com.admcode.screenmatch.dto;

import br.com.admcode.screenmatch.model.Categoria;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public record SerieDTO(Long id,
    String titulo,
    String lancamento,
    Integer totalTemporadas,
    Double votacao,
    Categoria genero,
    String duracao,
    String atores,
    String poster,
    String sinopse)  {
}
