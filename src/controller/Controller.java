/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import baza.DBBroker;
import baza.Konekcija;
import java.util.LinkedList;
import java.util.List;
import model.Angazovanje;
import model.Predmet;
import model.Profesor;
import model.Radnik;

/**
 *
 * @author admin
 */
public class Controller {
    
    private static Controller instance;
    private DBBroker dbb;
    private List<Radnik> sviRadnici;
    private Radnik ulogovaniRadnik;
    
    private Controller(){
        sviRadnici = new LinkedList<>();
        
        Radnik r1 = new Radnik(1,"djurdja","lazovic","djuki@gmail.com","djuki");
        Radnik r2 = new Radnik(1,"djurdj","lazovi","djuki1@gmail.com","djukis");
        Radnik r3 = new Radnik(1,"djurdjaaaa","lazoviccc","djuki222@gmail.com","djukiss");
        
        sviRadnici.add(r1);
        sviRadnici.add(r2);
        sviRadnici.add(r3);
        
        dbb = new DBBroker();
    }
    
    public static Controller getInstance(){
        if(instance==null){
            instance = new Controller();
        }
        return instance;
    }

    public boolean ulogujKorisnika(Radnik r) {
        if(sviRadnici.contains(r)){
            for(Radnik radnik: sviRadnici){
                if(radnik.equals(r))
                    ulogovaniRadnik = radnik;
            }
            return true;
        }
        
        return false;
        
    }

    public Radnik getUlogovaniRadnik() {
        return ulogovaniRadnik;
    }

    public boolean ubaciProfesora(Profesor p) {
        boolean dp = dbb.dodajProfesora(p);
        return dp;
    }

    public boolean dodajPredmet(Predmet p) {
        return dbb.dodajPredmet(p);
    }

    public List<Profesor> popuniTabelu() {
        return dbb.ucitajProfesore();
    }

    public List<Predmet> popuniComboBox() {
     return dbb.ucitajPredmete();
    }

    public boolean kreirajAngazovanje(Angazovanje a) {
        return dbb.kreirajAngazovanje(a);
    }

    public List<Angazovanje> ucitajPredmete(Profesor p) {
        return dbb.ucitajPredmeteZaProfesora(p);
    }

    public boolean obrisiAngazovanje(Angazovanje a) {
        return dbb.obrisiAngazovanje(a);
    }
    
    
    
}
