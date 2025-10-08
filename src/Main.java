//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        double unidadesthelegendofzelda = 5.0;
        double precio = 2.5;
        double preciototal= unidadesthelegendofzelda * precio;
        double rebaja = 10.0; // ← variable para el porcentaje de descuento

        System.out.println("Artículo: The Legend of Zelda");
        System.out.println("Unidades: " + unidadesthelegendofzelda);
        System.out.println("Subtotal: " + preciototal + " €");
        System.out.println("Descuento: " + rebaja + "%");

        double porcentaje = preciototal * 10 /100 ;
        double preciocondescuento = preciototal - porcentaje ;
        System.out.println("Total: " + preciocondescuento);


    }
}