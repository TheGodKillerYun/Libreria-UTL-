/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto17_mvc_biblioteca.controlador;

import javax.swing.JOptionPane;
import proyecto17_mvc_biblioteca.modelo.ConsultaLibro;
import proyecto17_mvc_biblioteca.modelo.Libro;
import proyecto17_mvc_biblioteca.vista.frmLibro;

/**
 *
 * @author thego
 */
public class CtrBiblioteca {
    
    private Libro libro;
    private ConsultaLibro consulta;
    private frmLibro vista;

    public CtrBiblioteca(Libro libro, ConsultaLibro consulta, frmLibro vista) {
        this.libro = libro;
        this.consulta = consulta;
        this.vista = vista;
        
        this.vista.getBtnGuardar().addActionListener(e->guardar());
        this.vista.getBtnBuscar().addActionListener(e->buscar());
        this.vista.getBtnModificar().addActionListener(e->modificar());
        this.vista.getBtnEliminar().addActionListener(e->eliminar());
        this.vista.getBtnLimpiar().addActionListener(e->limpiar());
        
    }
    
    public void iniciar(){
        vista.setTitle("Libros");
        vista.setLocationRelativeTo(null);
    }
    
    public void guardar(){
        this.libro.setIsbn(this.vista.getTxtIsbn().getText());
        this.libro.setTitulo(this.vista.getTxtTitulo().getText());
        this.libro.setAutor(this.vista.getTxtAutor().getText());
        this.libro.setEditorial(this.vista.getTxtEditorial().getText());
        this.libro.setStock(Integer.parseInt(this.vista.getTxtStock().getText()));
        
        if(this.consulta.registrar(libro)){
            JOptionPane.showMessageDialog(null,"Registro Guardado, chiriguillo");
        }else{
            JOptionPane.showMessageDialog(null,"Mamaste, chiriguillo");
        }
    }
    
    public void buscar(){
        this.libro.setIsbn(this.vista.getTxtIsbn().getText());
        
        if(this.consulta.buscar(libro)){
            this.vista.setTxtIsbn(this.libro.getIsbn());
            this.vista.setTxtTitulo(this.libro.getTitulo());
            this.vista.setTxtAutor(this.libro.getAutor());
            this.vista.setTxtEditorial(this.libro.getEditorial());
            this.vista.setTxtStock(Integer.toString(this.libro.getStock()));
            
        }else{
            JOptionPane.showMessageDialog(null,"No se encontró el chingao libro");
            this.limpiarFormulario();
        }
    }
    
    private void limpiarFormulario(){
        this.vista.getTxtIsbn().setText(null);
        this.vista.getTxtTitulo().setText(null);
        this.vista.getTxtAutor().setText(null);
        this.vista.getTxtEditorial().setText(null);
        this.vista.getTxtStock().setText(null);
    }
    
    public void modificar(){
        this.libro.setTitulo(this.vista.getTxtTitulo().getText());
        this.libro.setAutor(this.vista.getTxtAutor().getText());
        this.libro.setStock(Integer.parseInt(this.vista.getTxtStock().getText()));
        this.libro.setIsbn(this.vista.getTxtIsbn().getText());
        
        if(this.consulta.modificar(libro)){
            JOptionPane.showMessageDialog(null,"Modificacion exitosa");
        }else{
            JOptionPane.showMessageDialog(null,"ERROR al modificar");
        }
        this.limpiarFormulario();
    }
    
    public void eliminar(){
        this.libro.setIsbn(this.vista.getTxtIsbn().getText());
        
        if(this.consulta.eliminar(libro)){
            JOptionPane.showMessageDialog(null,"Eliminacion exitosa");
        }else{
            JOptionPane.showMessageDialog(null,"ERROR al eliminar");
        }
        this.limpiarFormulario();
    }
    
    private void limpiar(){
        this.limpiarFormulario();    
    }
}
