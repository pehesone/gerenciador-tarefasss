package br.com.uninter.gerenciadortarefas;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaRepository tarefaRepository;

    // Endpoint para CRIAR uma nova tarefa (POST)
    @PostMapping
    public Tarefa criarTarefa(@RequestBody Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }

    // Endpoint para LISTAR TODAS as tarefas (GET)
    @GetMapping
    public List<Tarefa> listarTodasAsTarefas() {
        return tarefaRepository.findAll();
    }

    // Endpoint para BUSCAR UMA tarefa pelo ID (GET)
    @GetMapping("/{id}")
    public Optional<Tarefa> buscarTarefaPorId(@PathVariable Long id) {
        return tarefaRepository.findById(id);
    }

    // Endpoint para ATUALIZAR uma tarefa (PUT)
    @PutMapping("/{id}")
    public Tarefa atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa detalhesTarefa) {
        Tarefa tarefa = tarefaRepository.findById(id).orElseThrow(() -> new RuntimeException("Tarefa não encontrada com id: " + id));
        
        tarefa.setNome(detalhesTarefa.getNome());
        tarefa.setDataEntrega(detalhesTarefa.getDataEntrega());
        tarefa.setResponsavel(detalhesTarefa.getResponsavel());

        return tarefaRepository.save(tarefa);
    }

    // Endpoint para DELETAR uma tarefa (DELETE)
    @DeleteMapping("/{id}")
    public void deletarTarefa(@PathVariable Long id) {
        tarefaRepository.deleteById(id);
    }
}