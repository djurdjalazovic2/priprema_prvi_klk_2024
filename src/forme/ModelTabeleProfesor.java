/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Profesor;

/**
 *
 * @author admin
 */
public class ModelTabeleProfesor extends AbstractTableModel {
    
    private final String[] kolone = {"Id","Ime", "Prezime", "Zvanje", "Email"};
    private List<Profesor> profesori = new ArrayList<>();
    
    public ModelTabeleProfesor(List<Profesor> profesori){
        this.profesori = profesori;
    }

    public List<Profesor> getProfesori() {
        return profesori;
    }
    
    @Override
    public int getRowCount() {
        return profesori.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Profesor p = profesori.get(rowIndex);
        switch (columnIndex) {
            case 0: return p.getId();
            case 1: return p.getIme();
            case 2: return p.getPrezime();
            case 3: return p.getZvanje().name();
            case 4: return p.getEmail();
             
            default:
                return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    
    
    
}
