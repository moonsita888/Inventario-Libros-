package view;

import javax.swing.*;
import java.awt.*;

public class LibroView extends JFrame {
    // Campos
    public JTextField txtId = new JTextField(6);
    public JTextField txtNombre = new JTextField(10);
    public JTextField txtGenero = new JTextField(10);
    public JTextField txtAutor = new JTextField(10);
    public JTextField txtAnio = new JTextField(6);
    public JTextField txtEditorial = new JTextField(10);
    public JTextField txtPaginas = new JTextField(6);

    // Botones
    public JButton btnAgregar = new JButton("Agregar");
    public JButton btnActualizar = new JButton("Actualizar");
    public JButton btnEliminar = new JButton("Eliminar");
    public JButton btnListar = new JButton("Listar");

    // Área de texto
    public JTextArea areaLista = new JTextArea(12, 50);

    public LibroView() {
        super("Gestor de Libros - CRUD con Archivos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelForm = new JPanel(new GridLayout(7, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Libro"));
        panelForm.add(new JLabel("ID del libro:"));
        panelForm.add(txtId);
        panelForm.add(new JLabel("Nombre:"));
        panelForm.add(txtNombre);
        panelForm.add(new JLabel("Género:"));
        panelForm.add(txtGenero);
        panelForm.add(new JLabel("Autor:"));
        panelForm.add(txtAutor);
        panelForm.add(new JLabel("Año de publicación:"));
        panelForm.add(txtAnio);
        panelForm.add(new JLabel("Editorial:"));
        panelForm.add(txtEditorial);
        panelForm.add(new JLabel("Número de páginas:"));
        panelForm.add(txtPaginas);
        add(panelForm, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnListar);
        add(panelBotones, BorderLayout.CENTER);

        areaLista.setEditable(false);
        add(new JScrollPane(areaLista), BorderLayout.SOUTH);
    }
}
