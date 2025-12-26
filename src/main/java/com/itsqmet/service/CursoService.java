package com.itsqmet.service;

import com.itsqmet.entity.Curso;
import com.itsqmet.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    // instancia del cursoRepository
    private CursoRepository cursoRepository;

    // LEER
    // @PreAuthorize("hasAnyRole('ADMIN','DOCENTE','ESTUDIANTE')")
    public List<Curso> mostrarCursos() {
        // findAll: "select * from cursos" son métodos de JPA
        return cursoRepository.findAll();
    }

    // BUSCAR POR ID
    public Optional<Curso> buscarCursoById(Long id) {
        return cursoRepository.findById(id);
    }

    // BUSCAR POR NOMBRE
    public List<Curso> buscarCursoPorNombre(String buscarCurso) {
        if (buscarCurso == null || buscarCurso.isEmpty()) {
            return cursoRepository.findAll();
        } else {
            return cursoRepository.findByNombreContainingIgnoreCase(buscarCurso);
        }
    }
    // GUARDAR CURSO

    public Curso guardarCurso(Curso curso) {
        cursoRepository.save(curso);
        return curso;
    }

    // ACTUALIZAR CURSO
    public Curso actualizarCurso(Long id, Curso curso) {
        Curso cursoExistente = buscarCursoById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        cursoExistente.setNombre(curso.getNombre());
        cursoExistente.setCupo(curso.getCupo());
        cursoExistente.setFecha(curso.getFecha());

        return cursoRepository.save(cursoExistente);
    }

    // ELIMINAR CURSO
    public void eliminarCurso(Long id) {
        Curso curso = buscarCursoById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Curso no existe"
                ));
        cursoRepository.delete(curso);
    }

}
