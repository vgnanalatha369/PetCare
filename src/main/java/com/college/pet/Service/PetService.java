package com.college.pet.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.college.pet.DAO.PetDAO;
import com.college.pet.Entity.Pet;

@Service
public class PetService {

    @Autowired
    private PetDAO dao;

    public Pet createPet(Pet pet) {

        pet.setPetId(null);

        if (pet.getRegistrationDate() == null) {
            pet.setRegistrationDate(LocalDate.now());
        }

        return dao.save(pet);
    }

    public List<Pet> getAllPets() {
        return dao.findAll();
    }

    public Pet getPetById(Long id) {

        return dao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pet not found"));
    }

    public Pet updatePet(Long id, Pet pet) {

        Pet existingPet = getPetById(id);

        existingPet.setPetName(pet.getPetName());
        existingPet.setPetType(pet.getPetType());
        existingPet.setBreed(pet.getBreed());
        existingPet.setAge(pet.getAge());
        existingPet.setOwnerName(pet.getOwnerName());
        existingPet.setOwnerPhone(pet.getOwnerPhone());

        if (pet.getRegistrationDate() != null) {
            existingPet.setRegistrationDate(pet.getRegistrationDate());
        }

        return dao.save(existingPet);
    }

    public String deletePet(Long id) {

        getPetById(id);

        dao.deleteById(id);

        return "Pet deleted successfully";
    }
}