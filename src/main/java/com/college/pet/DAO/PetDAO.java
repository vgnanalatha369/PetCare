package com.college.pet.DAO;

import java.util.List;
import java.util.Optional;

import com.college.pet.Entity.Pet;

public interface PetDAO {

    Pet save(Pet pet);

    List<Pet> findAll();

    Optional<Pet> findById(Long id);

    void deleteById(Long id);
}