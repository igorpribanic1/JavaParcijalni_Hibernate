package org.example.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "Polaznik")
public class Polaznik {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PolaznikID")
    private int polaznikID;

    @Column(name = "Ime")
    private String ime;

    @Column (name = "Prezime")
    private String prezime;

    @ManyToMany
    @JoinTable(name = "Upis",  joinColumns = @JoinColumn(name = "IDPolaznik"), inverseJoinColumns = @JoinColumn (name = "IDProgramObrazovanja"))
    private Set<ProgramObrazovanja> programiObrazovanja = new HashSet<ProgramObrazovanja>();

    public Polaznik() {
    }

    public Polaznik(String ime, String prezime) {
        this.ime = ime;
        this.prezime = prezime;
    }

    public int getPolaznikID() {
        return polaznikID;
    }

    public void setPolaznikID(int polaznikID) {
        this.polaznikID = polaznikID;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public Set<ProgramObrazovanja> getProgramiObrazovanja() {
        return programiObrazovanja;
    }

    public void setProgramiObrazovanja(Set<ProgramObrazovanja> programiObrazovanja) {
        this.programiObrazovanja = programiObrazovanja;
    }
}
