package com.educore.Educore.controller;

import com.educore.Educore.model.Curso;
import com.educore.Educore.service.CursosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cursos")
public class CursoController {

    @Autowired
    private CursosService cursosService;

    @GetMapping
    public ResponseEntity<List<Curso>> listarCursos() {
        return ResponseEntity.ok(cursosService.getCursos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarCurso(@PathVariable int id) {
        Curso curso = cursosService.getCursoId(id);
        if (curso == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Curso con ID " + id + " no encontrado");
        }
        return ResponseEntity.ok(curso);
    }

    @GetMapping("/buscar")
    public ResponseEntity<?> buscarPorNombre(@RequestParam String nombre) {
        List<Curso> cursos = cursosService.getCursosPorNombre(nombre);
        if (cursos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se encontraron cursos con el nombre: " + nombre);
        }
        return ResponseEntity.ok(cursos);
    }

    @GetMapping("/estado")
    public ResponseEntity<?> filtrarPorEstado(@RequestParam String estado) {
        List<Curso> cursos = cursosService.getCursosPorEstado(estado);
        if (cursos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se encontraron cursos con estado: " + estado);
        }
        return ResponseEntity.ok(cursos);
    }

    @GetMapping("/total")
    public ResponseEntity<Integer> totalCursos() {
        return ResponseEntity.ok(cursosService.totalCursos());
    }

    @PostMapping
    public ResponseEntity<Curso> agregarCurso(@RequestBody Curso curso) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cursosService.saveCurso(curso));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCurso(@PathVariable int id, @RequestBody Curso curso) {
        Curso existe = cursosService.getCursoId(id);
        if (existe == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Curso con ID " + id + " no encontrado");
        }
        curso.setId(id);
        return ResponseEntity.ok(cursosService.updateCurso(curso));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCurso(@PathVariable int id) {
        Curso existe = cursosService.getCursoId(id);
        if (existe == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Curso con ID " + id + " no encontrado");
        }
        return ResponseEntity.ok(cursosService.deleteCurso(id));
    }
}