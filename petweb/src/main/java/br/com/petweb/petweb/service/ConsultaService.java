package br.com.petweb.petweb.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.petweb.petweb.entity.Consulta;
import br.com.petweb.petweb.repository.ConsultaRepository;

@Service
public class ConsultaService {

    // injeção de dependência do repositório de consultas
    @Autowired
    private ConsultaRepository consultaRepository;

    // Método para salvar uma consulta
    public Consulta save(Consulta consulta) {

        return consultaRepository.save(consulta);
    }

    // Método para listar todas as consultas
    public List<Consulta> findAll() {

        return consultaRepository.findAll();
    }

    // Método para excluir uma consulta por ID
    public void deleteById(Integer id) {

        consultaRepository.deleteById(id);
    }

    // Método para encontrar uma consulta por ID
    public Consulta findById(Integer id) {

        return consultaRepository.findById(id).orElse(null);
    }
}