package com.educore.Educore.service;

import com.educore.Educore.model.Curso;
import com.educore.Educore.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CursosService {

    @Autowired
    private CursoRepository cursoRepository;

    public List<Curso> getCursos() {
        return cursoRepository.obtenerCursos();
    }

    public Curso getCursoId(int id) {
        return cursoRepository.buscarPorId(id);
    }

    public List<Curso> getCursosPorNombre(String nombre) {
        return cursoRepository.buscarPorCurso(nombre);
    }

    public List<Curso> getCursosPorEstado(String estado) {
        return cursoRepository.buscarPorEstado(estado);
    }

    public Curso saveCurso(Curso curso) {
        return cursoRepository.guardar(curso);
    }

    public Curso updateCurso(Curso curso) {
        return cursoRepository.actualizar(curso);
    }

    public String deleteCurso(int id) {
        cursoRepository.eliminar(id);
        return "Curso eliminado correctamente";
    }

    public int totalCursos() {
        return cursoRepository.totalCursos();
    }
}