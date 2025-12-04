public class GestorPedidos{
     private ItemMenu[] misPedidos;
    private int indice;

    public   GestorPedidos(int cantidad){
        misPedidos = new ItemMenu[cantidad];
        indice = 0; 
    }

     public void agregarPedido(ItemMenu itemMenu){
        if(indice < misPedidos.length){
            misPedidos[indice] = itemMenu;
            indice = indice +1;
        } else {
            System.out.println("No se pueden agregar mas pedidos");
        }
    }

    public void mostrarPedidos(){

        System.out.println("Lista de pedidos");

        for (int i = 0; i < indice; i = i +1) {
            System.out.println("Pedido: ");

            misPedidos[i].obtenerDetalles();;          
        }
    } 

     public void precioTotal(){
        double totalPrecio= 0;
        for (int i = 0; i < indice; i++) {
            totalPrecio= totalPrecio+misPedidos[i].getPrecio();
            
        }
        System.out.println("El total de salarios a pagar es: "+ totalPrecio);
}



    
}