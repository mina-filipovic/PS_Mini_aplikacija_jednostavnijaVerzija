/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Knjiga;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Autor;
import model.Zanr;

/**
 *
 * @author Mina
 */
public class DBBroker {

    public List<Knjiga> ucitajListuKnjigaIzBaze() {
        
        List<Knjiga> lista = new ArrayList<>();
        try{
            
            String upit = "SELECT * FROM KNJIGA k JOIN AUTOR a ON k.autorId = a.id";
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(upit);//sa ovom komandom smo praktivno dobili tabelu
            
            while(rs.next()){
                int id = rs.getInt("k.id");//kako se zovu u tabeli nazivi kolona identicno mora i u zagradi da stoji pazi na veliko i malo slovo!
                String naslov = rs.getString("k.naslov");
                int godIz = rs.getInt("k.godinaIzdanja");
                String ISBN = rs.getString("k.ISBN");
                String zanr = rs.getString("k.zanr");
                //System.out.println(zanr);
                //pretvaranje Stringa u Enum
                zanr = zanr.toUpperCase().replace(" ", "_");
                Zanr z = Zanr.valueOf(zanr);
                int idA = rs.getInt("a.id");
                String ime = rs.getString("a.ime");
                String prezime = rs.getString("a.prezime");
                String biografija = rs.getString("a.biografija");
                int godR = rs.getInt("a.godinaRodjenja");
                Autor a = new Autor(idA, ime, prezime, godR, biografija);
                
                
                //izvukli smo podatke i kreiramo objekat knjiga
               Knjiga k = new Knjiga(id, naslov, a, ISBN, godIz, z);
               lista.add(k);
               
                
            }
            
            
        }catch (SQLException ex){
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
       
        
        
        return lista;
    }

    public List<Autor> ucitajListuAutoraIzBaze() {
        List<Autor> lista = new ArrayList<>();
        try{
            
            String upit = "SELECT * FROM autor a";
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(upit);//sa ovom komandom smo praktivno dobili tabelu
            
            while(rs.next()){
               
                int idA = rs.getInt("a.id");
                String ime = rs.getString("a.ime");
                String prezime = rs.getString("a.prezime");
                String biografija = rs.getString("a.biografija");
                int godR = rs.getInt("a.godinaRodjenja");
                Autor a = new Autor(idA, ime, prezime, godR, biografija);
               lista.add(a);
               
            }
            
        }catch (SQLException ex){
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
       
        return lista;
    }

    public void obrisiKnjigu(int id) {
        try{
            String upit = "DELETE FROM KNJIGA WHERE id=?";
           
        PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(upit);
        ps.setInt(1, id);
         
        ps.executeUpdate();
        Konekcija.getInstance().getConnection().commit();
        }catch(SQLException ex){
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }

    public void dodajKnjigu(Knjiga novaKnjiga) {
        try {
            String upit = "INSERT INTO knjiga (naslov, autorId, ISBN, godinaIzdanja, zanr)"+ "VALUES(?,?,?,?,?)";
            PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(upit);
            //ps.setInt(1, novaKnjiga.getId());
            ps.setString(1, novaKnjiga.getNaslov());
            ps.setInt(2, novaKnjiga.getAutor().getId());
            ps.setString(3, novaKnjiga.getISBN());
            ps.setInt(4, novaKnjiga.getGodinaIzdanja());
            ps.setString(5, String.valueOf(novaKnjiga.getZanr()));
            
            ps.executeUpdate();
            Konekcija.getInstance().getConnection().commit();
            System.out.println("Uspesno dodato!!!");
        } catch (SQLException ex) {
           Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
    }

    public void azurirajKnjigu(Knjiga knjigaZaIzmenu) {
         try {
            String upit = "UPDATE KNJIGA SET naslov=?, autorId=?, godinaIzdanja=?,"+ "zanr=? WHERE id=?";
            PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(upit);
            //ps.setInt(1, novaKnjiga.getId());
            ps.setString(1, knjigaZaIzmenu.getNaslov());
            ps.setInt(2, knjigaZaIzmenu.getAutor().getId());
            ps.setInt(3, knjigaZaIzmenu.getGodinaIzdanja());
            ps.setString(4, String.valueOf(knjigaZaIzmenu.getZanr()));
            ps.setInt(5, knjigaZaIzmenu.getId());
            
            ps.executeUpdate();
            Konekcija.getInstance().getConnection().commit();
            System.out.println("Uspesno azurirano!!!");
        } catch (SQLException ex) {
           Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
}
