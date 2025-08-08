/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto17_mvc_biblioteca;

import proyecto17_mvc_biblioteca.controlador.CtrBiblioteca;
import proyecto17_mvc_biblioteca.modelo.ConsultaLibro;
import proyecto17_mvc_biblioteca.modelo.Libro;
import proyecto17_mvc_biblioteca.vista.frmLibro;

/**
 *
 * @author thego
 */
public class Proyecto17_Mvc_biblioteca {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        frmLibro vista = new frmLibro();
        Libro librito = new Libro();
        ConsultaLibro consulta = new ConsultaLibro();
        CtrBiblioteca controlador = new CtrBiblioteca(librito,consulta,vista);
        
        controlador.iniciar();
        vista.setVisible(true);
        
    }
    
}
