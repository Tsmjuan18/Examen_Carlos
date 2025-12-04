public class Bebida extends ItemMenu{
    private int volumenML;


     public Bebida (String id, String nombre, double precio, int volumenML){
        super(id,nombre,precio);
        this.volumenML=volumenML;                       
    }

    @Override

    public void obtenerDetalles(){
        System.out.println("Id: "+ getId()+ " Nombre: "+ getNombre()+ " Precio: "+getPrecio() + " Volumen en mililitros"+ volumenML );
    }

    public int getVolumenML() {
        return volumenML;
    }

    public void setVolumenML(int volumenML) {
        this.volumenML = volumenML;
    }

    

    
}