package com.aluracursos.forohub.domain.topico;

import java.time.LocalDateTime;

public record DatosListaTopico(
        Long id,
        String titulo,
        String autor,
        String curso,
        StatusTopico status,
        LocalDateTime fechaCreacion
) {

    public DatosListaTopico(Topico topico) {
        this(topico.getId(), topico.getTitulo(), topico.getAutor(), topico.getCurso(), topico.getStatus(), topico.getFechaCreacion());
    }
}
