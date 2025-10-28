package controller;

import model.Libro;
import model.LibroModel;
import view.LibroView;

import javax.swing.*;
import java.util.List;

public class LibroController {
    private LibroModel modelo;
    private LibroView vista;

    public LibroController(LibroModel modelo, LibroView vista) {
        this.modelo = modelo;
        this.vista = vista;
        inicializarEventos();
    }

    private void inicializarEventos() {
        vista.btnAgregar.addActionListener(e -> agregar());
        vista.btnActualizar.addActionListener(e -> actualizar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnListar.addActionListener(e -> listar());
    }

    private void agregar() {
        try {
            Libro libro = new Libro(
                    vista.txtId.getText(),
                    vista.txtNombre.getText(),
                    vista.txtGenero.getText(),
                    vista.txtAutor.getText(),
                    Integer.parseInt(vista.txtAnio.getText()),
                    vista.txtEditorial.getText(),
                    Integer.parseInt(vista.txtPaginas.getText())
            );
            modelo.guardar(libro);
            JOptionPane.showMessageDialog(vista, "Libro agregado correctamente.");
            limpiar();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Error: Verifique los campos numéricos.");
        }
    }

    private void actualizar() {
        try {
            Libro libro = new Libro(
                    vista.txtId.getText(),
                    vista.txtNombre.getText(),
                    vista.txtGenero.getText(),
                    vista.txtAutor.getText(),
                    Integer.parseInt(vista.txtAnio.getText()),
                    vista.txtEditorial.getText(),
                    Integer.parseInt(vista.txtPaginas.getText())
            );
            modelo.actualizar(libro);
            JOptionPane.showMessageDialog(vista, "Libro actualizado correctamente.");
            limpiar();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Error: Verifique los campos numéricos.");
        }
    }

    private void eliminar() {
        String id = vista.txtId.getText();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingrese el ID del libro a eliminar.");
            return;
        }
        modelo.eliminar(id);
        JOptionPane.showMessageDialog(vista, "Libro eliminado correctamente.");
        limpiar();
    }

    private void listar() {
        List<Libro> lista = modelo.listar();
        vista.areaLista.setText("");
        for (Libro l : lista) {
            vista.areaLista.append(l.toString() + "\n");
        }
    }

    private void limpiar() {
        vista.txtId.setText("");
        vista.txtNombre.setText("");
        vista.txtGenero.setText("");
        vista.txtAutor.setText("");
        vista.txtAnio.setText("");
        vista.txtEditorial.setText("");
        vista.txtPaginas.setText("");
    }
}