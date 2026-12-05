package com.college.pet.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.college.pet.Entity.Pet;

public interface PetRepository extends JpaRepository<Pet, Long> {

}