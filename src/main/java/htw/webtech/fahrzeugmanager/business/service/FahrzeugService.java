package htw.webtech.fahrzeugmanager.business.service;

import htw.webtech.fahrzeugmanager.persistance.entity.FahrzeugEntity;
import htw.webtech.fahrzeugmanager.persistance.repository.FahrzeugRepository;
import htw.webtech.fahrzeugmanager.rest.model.FahrzeugDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FahrzeugService {

    private final FahrzeugRepository fahrzeugRepository;

    public FahrzeugService(FahrzeugRepository fahrzeugRepository) {
        this.fahrzeugRepository = fahrzeugRepository;
    }

    public List<FahrzeugDTO> getAllFahrzeuge() {
        return fahrzeugRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public FahrzeugDTO createFahrzeug(FahrzeugDTO dto) {
        FahrzeugEntity entity = new FahrzeugEntity();
        entity.setMarke(dto.marke());
        entity.setModell(dto.modell());
        entity.setBaujahr(dto.baujahr());
        entity.setKilometerstand(dto.kilometerstand());
        entity.setEinkaufspreis(dto.einkaufspreis());
        entity.setVerkaufspreis(dto.verkaufspreis());
        entity.setFavorit(dto.favorit());
        entity.setReserviert(dto.reserviert());

        FahrzeugEntity saved = fahrzeugRepository.save(entity);
        return toDto(saved);
    }

    private FahrzeugDTO toDto(FahrzeugEntity e) {
        return new FahrzeugDTO(e.getId(), e.getMarke(), e.getModell(), e.getBaujahr(),
                e.getKilometerstand(), e.getEinkaufspreis(), e.getVerkaufspreis(),
                e.isFavorit(), e.isReserviert());
    }
}