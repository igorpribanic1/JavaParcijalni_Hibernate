package org.example.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "ProgramObrazovanja")
public class ProgramObrazovanja {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProgramObrazovanjaID")
    private int programObrazovanjaID;

    @Column(name = "Naziv")
    private String naziv;

    @Column(name ="CSVET")
    private int CSVET;

    @ManyToMany(mappedBy = "programiObrazovanja")
    private Set<Polaznik> polaznici = new HashSet<Polaznik>();

    public ProgramObrazovanja() {
    }

    public ProgramObrazovanja(String naziv, int CSVET) {
        this.naziv = naziv;
        this.CSVET = CSVET;
    }

    public int getProgramObrazovanjaID() {
        return programObrazovanjaID;
    }

    public void setProgramObrazovanjaID(int programObrazovanjaID) {
        this.programObrazovanjaID = programObrazovanjaID;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public int getCSVET() {
        return CSVET;
    }

    public void setCSVET(int CSVET) {
        this.CSVET = CSVET;
    }

    public Set<Polaznik> getPolaznici() {
        return polaznici;
    }

    public void setPolaznici(Set<Polaznik> polaznici) {
        this.polaznici = polaznici;
    }
}
