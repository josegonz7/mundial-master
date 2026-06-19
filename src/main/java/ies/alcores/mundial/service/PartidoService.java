package ies.alcores.mundial.service;

import ies.alcores.mundial.persistence.model.Partido;
import ies.alcores.mundial.persistence.repository.PartidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PartidoService {

    @Autowired
    private PartidoRepository partidoRepository;

    public List<Partido> findAll(){
        return this.partidoRepository.findAll();
    }
    public List<Partido> findGrupos(){
        return this.partidoRepository.findGrupos();
    }
    public List<Partido> findLocal() {return this.partidoRepository.findLocal();}
    public List<Partido> findSemifinales() {return this.partidoRepository.findSemifinales();
    }

}
