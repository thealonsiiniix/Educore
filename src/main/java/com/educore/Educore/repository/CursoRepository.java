package com.educore.Educore.repository;

import com.educore.Educore.model.Curso;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CursoRepository {

    private List<Curso> cursoList = new ArrayList<>();

    public CursoRepository() {
        cursoList.add(new Curso(1, "Vicente", "Zarate",     "22.131.342-9", "Desarrollo FullStack",  "ACTIVO",     "2024-03-10"));
        cursoList.add(new Curso(2, "Boris",   "Millalonco", "21.487.349-5", "Matemática Aplicada",   "ACTIVO",     "2024-02-15"));
        cursoList.add(new Curso(3, "María",   "López",      "14.567.890-1", "Diseño UX/UI",          "COMPLETADO", "2024-01-20"));
        cursoList.add(new Curso(4, "José",    "Martínez",   "15.678.901-2", "Ciberseguridad",        "ACTIVO",     "2024-03-05"));
        cursoList.add(new Curso(5, "Sofía",   "Torres",     "16.789.012-3", "Inteligencia Artificial","CANCELADO", "2023-11-01"));
    }

    public List<Curso> obtenerCursos() {
        return cursoList;
    }

    public Curso buscarPorId(int id) {
        for (Curso curso : cursoList) {
            if (curso.getId() == id) {
                return curso;
            }
        }
        return null;
    }

    public List<Curso> buscarPorCurso(String nombre) {
        List<Curso> resultado = new ArrayList<>();
        for (Curso curso : cursoList) {
            if (curso.getCurso().toLowerCase().contains(nombre.toLowerCase())) {
                resultado.add(curso);
            }
        }
        return resultado;
    }

    public List<Curso> buscarPorEstado(String estado) {
        List<Curso> resultado = new ArrayList<>();
        for (Curso curso : cursoList) {
            if (curso.getEstado().equalsIgnoreCase(estado)) {
                resultado.add(curso);
            }
        }
        return resultado;
    }

    public Curso guardar(Curso curso) {
        if (curso.getEstado() == null || curso.getEstado().isBlank()) {
            curso.setEstado("ACTIVO");
        }
        cursoList.add(curso);
        return curso;
    }

    public Curso actualizar(Curso curso) {
        int idPosicion = 0;
        for (int i = 0; i < cursoList.size(); i++) {
            if (cursoList.get(i).getId() == curso.getId()) {
                idPosicion = i;
            }
        }
        cursoList.set(idPosicion, curso);
        return curso;
    }

    public void eliminar(int id) {
        Curso curso = buscarPorId(id);
        if (curso != null) {
            cursoList.remove(curso);
        }
    }

    public int totalCursos() {
        return cursoList.size();
    }
}