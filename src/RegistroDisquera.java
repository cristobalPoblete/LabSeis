import java.util.ArrayList;
import java.util.*;
public class RegistroDisquera {
    private static RegistroDisquera instance;
    private ArrayList<String> NombresArtistas;

    private RegistroDisquera(){
        NombresArtistas = new ArrayList<>();
    }

    public static RegistroDisquera getInstance(){
        if(instance == null){
            instance = new RegistroDisquera();
        }
        return instance;
    }

    public void RegistrarArtista(String NombreArtista){
        NombresArtistas.add(NombreArtista);
    }

    public void MostrarArtistas(){
        if (NombresArtistas.isEmpty()){
            System.out.println("No existen artistas disponibles");
        } else {
            for (String NombreArtista : NombresArtistas) {
                System.out.println(NombreArtista);
            }
        }
    }

}
