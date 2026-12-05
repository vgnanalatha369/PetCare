package com.college.pet.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.college.pet.Entity.Pet;
import com.college.pet.Repository.PetRepository;

@Repository
public class PetDAOImpl implements PetDAO {

    @Autowired
    private PetRepository repository;

    @Override
    public Pet save(Pet pet) {
        return repository.save(pet);
    }

    @Override
    public List<Pet> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Pet> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}