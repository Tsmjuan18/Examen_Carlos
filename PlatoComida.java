public class PlatoComida extends ItemMenu {
    private Boolean esVegetariano;
    

    public PlatoComida (String id, String nombre, double precio, Boolean esVegetariano){
        super(id,nombre,precio);
        this.esVegetariano=esVegetariano;
                
    }
     @Override

    public void obtenerDetalles(){
        System.out.println("Id: "+ getId()+ " Nombre del plato: "+ getNombre()+ " Precio: "+getPrecio() + " Es vegetariano"+ esVegetariano);
    }
     public Boolean getEsVegetariano() {
         return esVegetariano;
     }
     public void setEsVegetariano(Boolean esVegetariano) {
         this.esVegetariano = esVegetariano;
     }


    
}
