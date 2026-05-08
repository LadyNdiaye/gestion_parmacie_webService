package sn.CoursWebServices.gestion_pharmacie.entities;



import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

    @Entity
    @Getter
    @Setter
    public class Pharmacie {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        @Column(nullable = false)
        private String nom;

        @Column(nullable = false)
        private String localite;

        @Column(nullable = false)
        private String adresse;

        @Column(nullable = false)
        private String tel;

        private String email;


    }


