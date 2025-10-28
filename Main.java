import model.LibroModel;
import view.LibroView;
import controller.LibroController;

public class Main {
    public static void main(String[] args) {
        LibroModel modelo = new LibroModel();
        LibroView vista = new LibroView();
        new LibroController(modelo, vista);
        vista.setVisible(true);
    }
}
