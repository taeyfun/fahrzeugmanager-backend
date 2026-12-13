package htw.webtech.fahrzeugmanager.persistance.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "fahrzeug")
public class FahrzeugEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String marke;
    private String modell;
    private int baujahr;
    private int kilometerstand;
    private BigDecimal einkaufspreis;
    private BigDecimal verkaufspreis;
    private boolean favorit;
    private boolean reserviert;

    public FahrzeugEntity() {
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMarke() { return marke; }
    public void setMarke(String marke) { this.marke = marke; }

    public String getModell() { return modell; }
    public void setModell(String modell) { this.modell = modell; }

    public int getBaujahr() { return baujahr; }
    public void setBaujahr(int baujahr) { this.baujahr = baujahr; }

    public int getKilometerstand() { return kilometerstand; }
    public void setKilometerstand(int kilometerstand) { this.kilometerstand = kilometerstand; }

    public BigDecimal getEinkaufspreis() { return einkaufspreis; }
    public void setEinkaufspreis(BigDecimal einkaufspreis) { this.einkaufspreis = einkaufspreis; }

    public BigDecimal getVerkaufspreis() { return verkaufspreis; }
    public void setVerkaufspreis(BigDecimal verkaufspreis) { this.verkaufspreis = verkaufspreis; }

    public boolean isFavorit() { return favorit; }
    public void setFavorit(boolean favorit) { this.favorit = favorit; }

    public boolean isReserviert() { return reserviert; }
    public void setReserviert(boolean reserviert) { this.reserviert = reserviert; }
}