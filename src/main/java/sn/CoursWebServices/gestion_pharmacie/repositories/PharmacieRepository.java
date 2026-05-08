package sn.CoursWebServices.gestion_pharmacie.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.CoursWebServices.gestion_pharmacie.entities.Pharmacie;


import java.util.Optional;

@Repository
public interface PharmacieRepository extends JpaRepository<Pharmacie, Integer> {


    Optional<Pharmacie> findByNomAndLocalite(String nom, String localite);



}