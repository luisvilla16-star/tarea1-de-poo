import Controlador.Controlador;
import Melodo.Catalogo;
import Vista.Vista;
public class Main {
    public static void main(String[] args) {
        Catalogo modelo = new Catalogo();
        Vista vista = new Vista();
        Controlador controlador = new Controlador(modelo, vista);
        controlador.iniciar();

    }
}
