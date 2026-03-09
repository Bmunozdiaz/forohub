package com.aluracursos.forohub.domain.topico;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository repository;

    @Transactional
    public DatosDetalleTopico registrarTopico(DatosRegistroTopico datos) {
        if (repository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            throw new RuntimeException("Error. Ya existe un tópico con ese titulo y mensaje!");
        }
        var topico = new Topico(datos);
        repository.save(topico);
        return new DatosDetalleTopico(topico);
    } //Cierra registrarTopico

    public Page<DatosListaTopico> listarTopico(Pageable paginacion) {
        return repository.findAll(paginacion).map(DatosListaTopico::new);
    } // Cierra el listarTopico

    public DatosDetalleTopico detallarTopico(Long id) {
        var topico = repository.findById(id).orElseThrow(EntityNotFoundException::new);
        return new DatosDetalleTopico(topico);
    } //Cierra el detallarTopico

    @Transactional
    public DatosDetalleTopico actualizarTopico(Long id, DatosActualizacionTopico datos) {
        var topico = repository.findById(id).orElseThrow(EntityNotFoundException::new);
        topico.actualizarTopico(datos);
        return new DatosDetalleTopico(topico);
    }

    @Transactional
    public void eliminarTopico(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException();
        }
        repository.deleteById(id);
    }

}
