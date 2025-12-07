/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Knjiga;

/**
 *
 * @author Mina
 */
public class ModelTabeleKnjige extends AbstractTableModel {
    //koji ce redovi da se tu nalaze: redovi ce biti knjige
    private List<Knjiga>listaKnjiga;
    //koje kolone zelimo:
    private final String[] kolone= {"id","Naslov","Autor","ISBN","Godina izdanja"};
    
    public ModelTabeleKnjige(List<Knjiga>listaKnjiga){
        this.listaKnjiga=listaKnjiga;
    }
    
    
    
    @Override
    public int getRowCount() {
        return listaKnjiga.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        //iz nase liste uzecemo prvo el na i-tom indeksu
        Knjiga knjiga = listaKnjiga.get(rowIndex);
        //sada treba da vidimo koliki je indeks za kolonu, npr ako je 0, vracamo naslov ako je 2 vracamo ISBN..itd
        //koristimo switch-case
        
        switch (columnIndex){
            case 0:
                return knjiga.getId();
            case 1:
                return knjiga.getNaslov();
            case 2:
                return knjiga.getAutor().getIme()+ " "+ knjiga.getAutor().getPrezime();
            case 3:
                return knjiga.getISBN();
            case 4:
                return knjiga.getGodinaIzdanja();
            default:
                return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        
        return kolone[column];
    }

    void osveziPodatke() {
        fireTableDataChanged();
    }

    public List<Knjiga> getListaKnjiga() {
        return listaKnjiga;
    }

    public void setListaKnjiga(List<Knjiga> listaKnjiga) {
        this.listaKnjiga = listaKnjiga;
    }
    
    
    
}
