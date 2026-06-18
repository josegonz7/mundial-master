package ies.alcores.mundial.persistence.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.Date;

@Data
@Document(collection = "partidos")
public class Partido {

    @Id
    private int id;

    private String fase;
    private String grupo;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha;
    private String estadio;
    private String ciudad;
    private String equipoLocal;
    private String equipoVisitante;
    private int golesLocal;
    private int golesVisitante;
    private int asistencia;
}
