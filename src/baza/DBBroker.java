/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;

import model.Profesor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Angazovanje;
import model.Predmet;
import model.Zvanje;

/**
 *
 * @author admin
 */
public class DBBroker {

    public boolean dodajProfesora(Profesor p) {
        String upit = "insert into profesor(ime,prezime,zvanje,email) values (?,?,?,?)";
        try {
            PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(upit);
            ps.setString(1, p.getIme());
            ps.setString(2, p.getPrezime());
            ps.setString(3, p.getZvanje().name());
            ps.setString(4, p.getEmail());
            int rez = ps.executeUpdate();
            if (rez == 0) {
                return false;
            }
            Konekcija.getInstance().getConnection().commit();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    public boolean dodajPredmet(Predmet p) {
        try {
            String upit = "insert into predmet(naziv,kod,espb) values (?,?,?)";
            PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(upit);
            ps.setString(1, p.getNaziv());
            ps.setString(2, p.getKod());
            ps.setInt(3, p.getEspb());
            int rez = ps.executeUpdate();
            if (rez == 0) {
                return false;
            }
            Konekcija.getInstance().getConnection().commit();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    public List<Profesor> ucitajProfesore() {
        String upit = "select* from profesor";
        List<Profesor> profesori = new ArrayList<>();
        try {
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(upit);
            while (rs.next()) {
                int id = rs.getInt("id");
                String ime = rs.getString("ime");
                String prezime = rs.getString("Prezime");
                String zv = rs.getString("zvanje");
                Zvanje zvanje = Zvanje.valueOf(zv);
                String email = rs.getString("email");

                Profesor p = new Profesor(id, ime, prezime, zvanje, email);
                profesori.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return profesori;
    }

    public List<Predmet> ucitajPredmete() {
        List<Predmet> predmeti = new ArrayList<>();
        String upit = "select* from predmet";
        try {
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(upit);
            while (rs.next()) {
                int id = rs.getInt("id");
                String naziv = rs.getString("naziv");
                String kod = rs.getString("kod");
                int espb = rs.getInt("espb");
                Predmet p = new Predmet(id, naziv, kod, espb);
                predmeti.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return predmeti;

    }

    public boolean kreirajAngazovanje(Angazovanje a) {
        String upit = "insert into profpred(profesor_id, predmet_id) values (?,?)";
        try {
            PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(upit);
            ps.setInt(1, a.getProfesor().getId());
            ps.setInt(2, a.getPredmet().getId());
            int rez = ps.executeUpdate();
            if (rez == 0) {
                return false;
            }
            Konekcija.getInstance().getConnection().commit();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    public List<Angazovanje> ucitajPredmeteZaProfesora(Profesor p) {
        List<Angazovanje> angazovanja = new ArrayList<>();
        String upit = "select* from profpred join predmet on (profpred.predmet_id = predmet.id) where profesor_id =" + p.getId();
        try {
            Statement ps = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = ps.executeQuery(upit);
            while (rs.next()) {
                int id = rs.getInt("predmet_id");
                String naziv = rs.getString("naziv");
                String kod = rs.getString("kod");
                int espb = rs.getInt("espb");
                
                Predmet predmet =new Predmet(id, naziv, kod, espb);
                Angazovanje a = new Angazovanje(p, predmet);
                angazovanja.add(a);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return angazovanja;
    }

    public boolean obrisiAngazovanje(Angazovanje a) {
        String upit = "DELETE FROM PROFPRED WHERE PROFESOR_ID="+a.getProfesor().getId()+" AND PREDMET_ID="+a.getPredmet().getId();
        
        try {
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            int rez = st.executeUpdate(upit);
            Konekcija.getInstance().getConnection().commit();
            if(rez>0)
                return true;
            return false;
            
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return true;
    }

}
