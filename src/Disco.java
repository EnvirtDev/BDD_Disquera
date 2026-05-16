import java.util.Scanner;
public class Disco {
    // atributos
    private String nombre;
    private String banda;
    private String codigo_tipo;
    private int fecha;
    private int precio;
    private int tracks;
    private boolean es_deluxe;
    Scanner entrada = new Scanner(System.in);
    
    // metodos -> comportamiento o accion del objeto
    //METODOS getters & setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getBanda() {
        return banda;
    }
    public void setBanda(String banda) {
        this.banda = banda;
    }
    public String getCodigo_tipo() {
        return codigo_tipo;
    }
    public void setCodigo_tipo(String codigo_tipo) {
        this.codigo_tipo = codigo_tipo;
    }
    public int getFecha() {
        return fecha;
    }
    public void setFecha(int fecha) {
        this.fecha = fecha;
    }
    public int getTracks() {
        return tracks;
    }
    public void setTracks(int tracks) {
        this.tracks = tracks;
    }
     //Este metodo sirve para mostrar el sotck que hay de cada disco
    public void stock(int unidades,boolean hay_stock){
        if (unidades == 5){
            System.out.println("Casi no quedan unidades disponibles!");
        }if (unidades <=25){
            System.out.println("Estan quedando pocas unidades disponibles!");
        }
        if (unidades >= 50){
            System.out.println("Hay unidades disponibles!");
        }
        if (unidades >= 100){
            System.out.println("Hay muchas unidades disponibles!");
        }
        

    }
     //Este metodo pregunta el tipo de categoria y va cambiando el precio del disco
    public void categoria(){
        if (es_deluxe == true){
            precio=precio+5000;
            System.out.println("El cd es edicion deluxe");
        }else{
            System.out.println("El cd no es edicion deluxe");
        }

        if (codigo_tipo == "A"){
            precio=30000;
            System.out.println("El precio es de: $"+precio);
        }else if(codigo_tipo == "B"){
            precio=20000;
            System.out.println("El precio es de: $"+precio);
        }else if(codigo_tipo == "C"){
            precio=15000;
            System.out.println("El precio es de: $"+precio);
        }else{
            System.out.println("El codigo proporcionado no es el adecuado");
        }
    }
    
    
}
