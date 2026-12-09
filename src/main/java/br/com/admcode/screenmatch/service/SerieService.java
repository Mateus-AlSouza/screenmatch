package br.com.admcode.screenmatch.service;

import br.com.admcode.screenmatch.dto.SerieDTO;
import br.com.admcode.screenmatch.model.Serie;
import br.com.admcode.screenmatch.repository.SerieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SerieService {
    @Autowired
    private SerieRepository repositorio;

    private List<SerieDTO> converteDados(List<Serie> series){
        return series.stream().map(s -> new SerieDTO(s.getId(),s.getTitulo(),s.getLancamento(),s.getTotalTemporadas(),s.getVotacao(),s.getGenero(),s.getDuracao(),s.getAtores(),s.getPoster(),s.getSinopse()))
                .collect(Collectors.toList());
    }

    public List<SerieDTO> obterTodasAsSeries(){
        return converteDados(repositorio.findAll());
    }


    public List<SerieDTO> findTop5ByOrderByVotacaoDesc() {
        return converteDados(repositorio.findTop5ByOrderByVotacaoDesc());
    }


    public List<SerieDTO> findTop5ByOrderByEpisodiosDataLancamentoDesc() {
        return converteDados(repositorio.findTop5ByOrderByEpisodiosDataLancamentoDesc());
    }


    public SerieDTO findById(Long id) {
        Optional<Serie> serie = repositorio.findById(id);
        if (serie.isPresent()){
            Serie s = serie.get();
            return new SerieDTO(s.getId(),s.getTitulo(),s.getLancamento(),s.getTotalTemporadas(),s.getVotacao(),s.getGenero(),s.getDuracao(),s.getAtores(),s.getPoster(),s.getSinopse());
        }
        return null;
    }
}
