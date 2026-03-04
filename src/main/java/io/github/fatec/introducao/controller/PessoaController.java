package io.github.fatec.introducao.controller;

import io.github.fatec.introducao.model.Pessoa;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    // Lista para simular o banco de dados temporário
    private final List<Pessoa> bancoDeDados = new ArrayList<>();
    private Long idAtual = 1L;

    @GetMapping
    public List<Pessoa> listarTodas() {
        return bancoDeDados;
    }

    @PostMapping
    public Pessoa criarPessoa(@RequestBody Pessoa pessoa) {
        pessoa.setId(idAtual++);
        bancoDeDados.add(pessoa);
        return pessoa; // Retornando a entidade toda
    }

    @PutMapping("/{id}")
    public Pessoa atualizarPessoa(@PathVariable Long id, @RequestBody Pessoa pessoaAtualizada) {
        for (Pessoa p : bancoDeDados) {
            if (p.getId().equals(id)) {
                p.setNome(pessoaAtualizada.getNome());
                p.setTelefone(pessoaAtualizada.getTelefone());
                p.setEndereco(pessoaAtualizada.getEndereco());
                return p;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deletarPessoa(@PathVariable Long id) {
        boolean removido = bancoDeDados.removeIf(p -> p.getId().equals(id));
        if (removido) {
            return "usuario " + id + " Deletado";
        }
        return "usuario " + id + " NaoEncontrado";
    }
}
