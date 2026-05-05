package com.example.springbootdb.repository;

import com.example.springbootdb.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UtilisateurRepository extends JpaRepository<Utilisateur,
        Long> {
// Nous pouvons ajouter des méthodes de recherche personnalisées ici, par exemple :
    Utilisateur findByNom(String nom);
}