package ies.alcores.mundial.persistence.repository;

import ies.alcores.mundial.persistence.model.Partido;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface PartidoRepository extends MongoRepository<Partido, Integer> {

    @Query("{grupo: 'A'}")
    List<Partido> findGrupos();
    @Query("{fase: 'Semifinal'}")
    List<Partido> findSemifinales();

    @Query("{$expr:{$gt:['$golesLocal','$golesVisitante']}}")
    List<Partido> findLocal();
}
