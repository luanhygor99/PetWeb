package br.com.petweb.petweb.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.petweb.petweb.entity.Animal;
import br.com.petweb.petweb.repository.AnimalRepository;

@Service
public class AnimalService {

     //injeção de depêndencia do repositório de animals
    @Autowired
    private AnimalRepository animalRepository;

    //Método para salvar um animal
    public Animal save(Animal animal) {
        return animalRepository.save(animal);
    }

    //Método para listar todos os animals
    public List<Animal> findAll() {
        return animalRepository.findAll();
    }

    //Método para excluir um animal po ID
    public void deleteById(Integer id){
        animalRepository.deleteById(id);
    }

    //Método para encontrar um animal por ID
    public Animal findById(Integer id){
        return animalRepository.findById(id).orElse(null);
    }
    
}
