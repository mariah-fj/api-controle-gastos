package com.example.controlegastos;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/despesas")
public class DespesaController {

    private final DespesaRepository repository;

    public DespesaController(DespesaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Despesa> listar() {
        return repository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Despesa criar(@Valid @RequestBody Despesa despesa) {
        return repository.save(despesa);
    }
    @PutMapping("/{id}")
    public Despesa editar(@PathVariable("id") Long id, @Valid @RequestBody Despesa dados) {
        Despesa despesa = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        despesa.setDescricao(dados.getDescricao());
        despesa.setValor(dados.getValor());
        despesa.setCategoria(dados.getCategoria());
        despesa.setData(dados.getData());
        return repository.save(despesa);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void apagar(@PathVariable("id") Long id) {
        repository.deleteById(id);
    }
}