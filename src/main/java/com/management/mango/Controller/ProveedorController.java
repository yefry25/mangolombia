package com.management.mango.Controller;

import com.management.mango.Entities.Proveedor;
import com.management.mango.Service.ProveedorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/proveedores")
@RequiredArgsConstructor
public class ProveedorController
{
    private final ProveedorService proveedorService;

    @GetMapping("/")
    public String home() {
        return "main";
    }

    @GetMapping
    public String listar(Model m) {
        m.addAttribute("proveedores", proveedorService.listarTodos());
        return "lista";
    }

    @GetMapping({"/nuevo", "/editar/{id}"})
    public String form(@PathVariable(required = false) Long id, Model m) {
        m.addAttribute("proveedor", id == null ? new Proveedor() : proveedorService.obtenerPorId(id));
        m.addAttribute("mensajeExito", "Proveedor guardado correctamente");
        return "formulario";
    }

    @PostMapping
    public String guardar(@ModelAttribute Proveedor p, BindingResult r) {
        if (r.hasErrors()) return "formulario";
        proveedorService.guardar(p);
        return "redirect:/proveedores";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, Model model) {

        try
        {
            proveedorService.eliminar(id);
            model.addAttribute("mensajeExito", "Proveedor eliminado correctamente");
            return "redirect:/proveedores";
        } catch (Exception e)
        {
            model.addAttribute("mensajeError", "Error al eliminar el proveedor");
            throw new RuntimeException(e);
        }
    }
}
