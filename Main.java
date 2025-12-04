import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" ¿Cuantos pedidos desea registrar?");
        int cantidad = sc.nextInt();
        sc.nextLine();
        GestorPedidos gestor = new GestorPedidos(cantidad);

        for (int i = 0; i < cantidad; i++) {
            System.out.println("REGISTRO DE PEDIDOS");

             int tipoPedido;

            do {
                System.out.println("Ingrese el tipo de pedido (1= plato de comida 2= Bebida)");
                tipoPedido = sc.nextInt();
                sc.nextLine();

                if (tipoPedido != 1 && tipoPedido != 2) {
                    System.out.println("Opcion inválida. Intentelo de nuevo");
                }
            } while (tipoPedido != 1 && tipoPedido != 2 );

            System.out.println("Ingrese el id: ");
            String id = sc.nextLine();

            System.out.println("Ingrese el nombre del plato o de la bebida: ");
            String nombre = sc.nextLine();

            System.out.println("Ingrese el precio ");
            double precio = sc.nextInt();


            if (tipoPedido == 1) {
                System.out.println("El plato que quiere es vegetariano?  "+ "\n"+ "Responde true o false");
                Boolean esvegetariano= sc.nextBoolean();
                

                ItemMenu menu = new PlatoComida(id, nombre, precio, esvegetariano);
                gestor.agregarPedido(menu);

            } else if (tipoPedido == 2) {
                System.out.println("Volumen en mililitros : ");
                int  volumenML = sc.nextInt();

                ItemMenu menu = new Bebida(id, nombre, precio, volumenML);
                gestor.agregarPedido(menu);

            }         
            
            
            
            
            
        }
        
        gestor.mostrarPedidos();
        gestor.precioTotal();    
        
    }    
}
