package com.itsqmet.controler;

import com.itsqmet.entity.Curso;
import com.itsqmet.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/cursos")
public class CursoControler {

    @Autowired
    private CursoService cursoService;

    //leer
    @GetMapping
    public String listaCursos(@RequestParam(name = "buscarCurso",
            required = false,
            defaultValue = "") String buscarCurso, Model model) {
        List<Curso> cursos = cursoService.buscarCursoPorNombre(buscarCurso);
        model.addAttribute("buscarCurso", buscarCurso);
        model.addAttribute("cursos", cursos);
        return "pages/listaCursos";
    }

    // GUARDAR
    // 1. llamar al formulario
    @GetMapping("/formCurso")
    public String formularioCurso(Model model) {
        Curso curso = new Curso();
        model.addAttribute("curso", curso);
        return "pages/formCurso";
    }

    // 2. enviar los datos
    @PostMapping("/registrarCurso")
    public String guardarCurso(@Valid @ModelAttribute Curso curso) {
        cursoService.guardarCurso(curso);
        return "redirect:/cursos";
    }

    // ACTUALIZAR
    @GetMapping("/editarCurso/{id}")
    public String actualizarCurso(@PathVariable Long id, Model model) {
        Optional<Curso> curso = cursoService.buscarCursoById(id);
        model.addAttribute("curso", curso);
        return "pages/formCurso";
    }

    // ELIMINAR
    @DeleteMapping("/eliminarCurso/{id}")
    public String eliminarCurso(@PathVariable Long id) {
        cursoService.eliminarCurso(id);
        return "redirect:/cursos";
    }

}
