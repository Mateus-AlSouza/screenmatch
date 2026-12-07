package br.com.admcode.screenmatch.controller;

import br.com.admcode.screenmatch.dto.SerieDTO;
import br.com.admcode.screenmatch.model.Serie;
import br.com.admcode.screenmatch.repository.SerieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class SerieController {

    @Autowired
    private SerieRepository repositorio;

    @GetMapping("/series")
    public List<SerieDTO> obterSeries(){
        return repositorio.findAll().stream().map(s -> new SerieDTO(s.getId(),s.getTitulo(),s.getLancamento(),s.getTotalTemporadas(),s.getVotacao(),s.getGenero(),s.getDuracao(),s.getAtores(),s.getPoster(),s.getSinopse()))
                .collect(Collectors.toList());
    }


}
