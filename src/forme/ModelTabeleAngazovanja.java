/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Angazovanje;
import model.Predmet;

/**
 *
 * @author admin
 */
public class ModelTabeleAngazovanja extends AbstractTableModel {
    
    private final String[] kolone = {"Naziv", "Kod", "Espb"};
    private List<Angazovanje> angazovanja = new ArrayList<>();

    public List<Angazovanje> getAngazovanja() {
        return angazovanja;
    }
    
    
    
   public ModelTabeleAngazovanja(){
        
    }
   public ModelTabeleAngazovanja(List<Angazovanje> angazovanja){
       this.angazovanja = angazovanja;
   }
    
    @Override
    public int getRowCount() {
        return angazovanja.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Angazovanje a = angazovanja.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> a.getPredmet().getNaziv();
            case 1 -> a.getPredmet().getKod();
            case 2 -> a.getPredmet().getEspb();
            default -> "N/A";
        };
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    
}
