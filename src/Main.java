public class Main {
    public static void main(String[] args) {

        RegistroDisquera DepartamentoMarketing = RegistroDisquera.getInstance();
        RegistroDisquera DepartamentoProduccion =  RegistroDisquera.getInstance();

        DepartamentoMarketing.RegistrarArtista("Dualipa");
        DepartamentoMarketing.RegistrarArtista("The Weeknd");

        DepartamentoProduccion.RegistrarArtista("Rosalia");

        DepartamentoProduccion.MostrarArtistas();


        System.out.println("DepartamentoMarketing y DepartamentoProduccion ocupan el mismo espacio?");
        System.out.println(DepartamentoMarketing == DepartamentoProduccion);


    }
}
