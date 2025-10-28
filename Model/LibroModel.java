package model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class LibroModel {
    private final String archivo = "libros.txt";

    // Guardar nuevo libro
    public void guardar(Libro libro) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo, true))) {
            bw.write(libro.toString());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Leer todos los libros
    public List<Libro> listar() {
        List<Libro> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                Libro l = Libro.fromString(linea);
                if (l != null) lista.add(l);
            }
        } catch (IOException e) {
            // Si el archivo no existe, no pasa nada
        }
        return lista;
    }

    // Actualizar libro existente
    public void actualizar(Libro actualizado) {
        List<Libro> lista = listar();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (Libro l : lista) {
                if (l.getId().equals(actualizado.getId())) {
                    bw.write(actualizado.toString());
                } else {
                    bw.write(l.toString());
                }
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Eliminar libro por ID
    public void eliminar(String id) {
        List<Libro> lista = listar();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (Libro l : lista) {
                if (!l.getId().equals(id)) {
                    bw.write(l.toString());
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}