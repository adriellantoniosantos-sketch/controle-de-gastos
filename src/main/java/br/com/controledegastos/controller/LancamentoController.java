package br.com.controledegastos.controller;

import br.com.controledegastos.model.Lancamento;
import br.com.controledegastos.model.TipoLancamento;
import br.com.controledegastos.repository.LancamentoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/lancamentos")
public class LancamentoController {

    private final LancamentoRepository repository;

    public LancamentoController(LancamentoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("lancamentos", repository.findAll());
        model.addAttribute("tipos", TipoLancamento.values());
        return "index";
    }

    @PostMapping
    public String salvar(@ModelAttribute Lancamento lancamento, Model model) {
        repository.save(lancamento);
        model.addAttribute("lancamentos", repository.findAll());
        return "index :: lista-lancamentos";
    }

    @DeleteMapping("/{id}")
    public String excluir(@PathVariable Long id, Model model) {
        repository.deleteById(id);
        model.addAttribute("lancamentos", repository.findAll());
        return "index :: lista-lancamentos";
    }
}