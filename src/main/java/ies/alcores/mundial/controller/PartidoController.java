package ies.alcores.mundial.controller;

import ies.alcores.mundial.persistence.model.Partido;
import ies.alcores.mundial.service.PartidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/partidos")
public class PartidoController {

    @Autowired
    private PartidoService partidoService;

    @GetMapping
    public ResponseEntity<List<Partido>> getAll(){
        return ResponseEntity.ok(this.partidoService.findAll());
    }


    @GetMapping("/grupos")
    public ResponseEntity<List<Partido>> getGrupos() {
        return ResponseEntity.ok(this.partidoService.findGrupos());
    }

    @GetMapping("/semifinales")
    public ResponseEntity<List<Partido>> getSemifinales() {
        return ResponseEntity.ok(this.partidoService.findSemifinales());
    }
    @GetMapping("/local")
    public ResponseEntity<List<Partido>> getlocal() {
        return ResponseEntity.ok(this.partidoService.findLocal());
    }
}
