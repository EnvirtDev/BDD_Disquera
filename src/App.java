public class App {
    public static void main(String[] args) {
        Disco disco1 = new Disco();
        disco1.setNombre("Californication");
        disco1.setBanda("Red hot chilli peppers");
        disco1.setCodigo_tipo("A");
        disco1.setFecha(1999);
        disco1.setTracks(14);

        System.out.println("Disco: "+disco1.getNombre());
        System.out.println("Banda: "+disco1.getBanda());
        System.out.println("Codigo: "+disco1.getCodigo_tipo());
        System.out.println("Año: "+disco1.getFecha());
        System.out.println("Tracks: "+disco1.getTracks());
    }
}
