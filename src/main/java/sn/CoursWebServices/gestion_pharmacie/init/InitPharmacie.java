package sn.CoursWebServices.gestion_pharmacie.init;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import sn.CoursWebServices.gestion_pharmacie.entities.Pharmacie;
import sn.CoursWebServices.gestion_pharmacie.repositories.PharmacieRepository;

@Component
    @RequiredArgsConstructor
    @Slf4j
    @Profile({"dev","postgres"})
    public class InitPharmacie implements CommandLineRunner {
        private final PharmacieRepository pharmacieRepository;



        @Override
        public void run(String... args) throws Exception {
            log.info("Initialisation des données de la pharmacie");

            log.info("Données initialisées avec succès !");
            Pharmacie pharmacie = new Pharmacie();
            pharmacie.setNom("Chifa ya Salam");
            pharmacie.setLocalite("Darou Salam");
            pharmacie.setAdresse("Keur Massar");
            pharmacie.setTel("770296727");
            pharmacie.setEmail("Chifa@gmail.com");

            pharmacieRepository.save(pharmacie);

        }
    }

