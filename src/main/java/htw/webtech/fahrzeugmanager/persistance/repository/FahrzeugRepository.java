package htw.webtech.fahrzeugmanager.persistance.repository;

import htw.webtech.fahrzeugmanager.persistance.entity.FahrzeugEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FahrzeugRepository extends JpaRepository<FahrzeugEntity, Integer> {
}