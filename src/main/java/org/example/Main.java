package org.example;

import org.example.model.Polaznik;
import org.example.model.ProgramObrazovanja;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Polaznik polaznik1 = upisiPolaznika("Perica", "Bukić");
        Polaznik polaznik2 = upisiPolaznika("Marko", "Kraš");

        ProgramObrazovanja programObrazovanja1 = upisiProgramObrazovanja("Peti program obrazovanja", 6);
        ProgramObrazovanja programObrazovanja2 = upisiProgramObrazovanja("Šesti program obrazovanja", 7);

        upisiPolaznikaUProgramObrazovanja(polaznik1, programObrazovanja1);
        upisiPolaznikaUProgramObrazovanja(polaznik2, programObrazovanja2);

        prebaciPolaznikaUProgramObrazovanja(polaznik1, programObrazovanja1, programObrazovanja2);

        ispisiPodatkePrograma();

    }




    public static Polaznik upisiPolaznika(String ime, String prezime){
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Polaznik polaznik = new Polaznik(ime, prezime);
            session.save(polaznik);
            transaction.commit();
            System.out.println("Polaznik " + ime + " " + prezime + " uspješno je dodan u bazu!");
            return polaznik;
        } catch (Exception e) {
            System.err.println("Polaznik nije upisan u bazu!");
            throw new RuntimeException(e);
        }
    }



    public static ProgramObrazovanja upisiProgramObrazovanja(String naziv, int CSVET){
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            ProgramObrazovanja programObrazovanja = new ProgramObrazovanja(naziv, CSVET);
            session.save(programObrazovanja);
            transaction.commit();
            System.out.println("Program obrazovanja " + naziv + " (CSVET = " + CSVET + ") uspješno je dodan u bazu!");
            return programObrazovanja;
        } catch (Exception e) {
            System.err.println("Program obrazovanja nije upisan u bazu!");
            throw new RuntimeException(e);
        }
    }



    public static void upisiPolaznikaUProgramObrazovanja(Polaznik polaznik, ProgramObrazovanja programObrazovanja){
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Polaznik mergedPolaznik = session.merge(polaznik);
            ProgramObrazovanja mergedProgramObrazovanja = session.merge(programObrazovanja);
            if(mergedPolaznik != null && mergedProgramObrazovanja != null) {
                mergedPolaznik.getProgramiObrazovanja().add(mergedProgramObrazovanja);
                session.update(mergedPolaznik);
                transaction.commit();
                System.out.println("Polaznik " + mergedPolaznik.getIme() + " " + mergedPolaznik.getPrezime() + " je uspješno upisan u program" +
                        " obrazovanja " + mergedProgramObrazovanja.getNaziv() + " (CSVET = " + mergedProgramObrazovanja.getCSVET() + ")!");
            } else{
                System.err.println("Polaznika nije moguće upisati u željeni proigram obrazovanja (definirani objekti ne postoje)!");
            }
        } catch (Exception e) {
            System.err.println("Polaznika nije moguće upisati u željeni proigram obrazovanja!");
            throw new RuntimeException(e);
        }
    }



    public static void prebaciPolaznikaUProgramObrazovanja(Polaznik polaznik, ProgramObrazovanja stariProgramObrazovanja, ProgramObrazovanja noviProgramObrazovanja){
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Polaznik mergedPolaznik = session.merge(polaznik);
            ProgramObrazovanja mergedStariProgramObrazovanja = session.merge(stariProgramObrazovanja);
            ProgramObrazovanja mergedNoviProgramObrazovanja = session.merge(noviProgramObrazovanja);
            if(mergedPolaznik != null && mergedStariProgramObrazovanja != null && mergedNoviProgramObrazovanja !=null) {
                mergedPolaznik.getProgramiObrazovanja().remove(mergedStariProgramObrazovanja);
                mergedPolaznik.getProgramiObrazovanja().add(mergedNoviProgramObrazovanja);
                session.update(mergedPolaznik);
                transaction.commit();
                System.out.println("Polaznik " + mergedPolaznik.getIme() + " " + mergedPolaznik.getPrezime() + " je uspješno prebačen u program" +
                        " obrazovanja " + mergedNoviProgramObrazovanja.getNaziv() + " (CSVET = " + mergedNoviProgramObrazovanja.getCSVET() + ")!");
            } else{
                System.err.println("Polaznika nije moguće prebaciti u željeni proigram obrazovanja (definirani objekti ne postoje)!");
            }
        } catch (Exception e) {
            System.err.println("Polaznika nije moguće prebaciti u željeni proigram obrazovanja!");
            throw new RuntimeException(e);
        }
    }




    public static void ispisiPodatkePrograma(){
        String programID;
        String sql;
        Scanner sc = new Scanner(System.in);
        System.out.println("Upišite ID Programa obrazovanja za koji želite ispisati sve podatke: ");
        programID = sc.nextLine();

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            ProgramObrazovanja programObrazovanja = session.get(ProgramObrazovanja.class, Integer.valueOf(programID));

            if(programObrazovanja != null){
                System.out.println("Ispis podataka za traženi program obrazovanja");

                System.out.println("Naziv programa = " + programObrazovanja.getNaziv());
                System.out.println("CSVET = " + programObrazovanja.getCSVET());

                System.out.println("Upisani polaznici su:");
                programObrazovanja.getPolaznici().forEach(polaznik -> {
                    System.out.println(polaznik.getIme() + " " + polaznik.getPrezime());
                });

            } else{
                System.err.println("Traženi program obrazovanja ne postoji!");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}