import java.time.LocalDate;

public class Factura {
    private int numero;
    private LocalDate fecha;
    private String nombrecliente;
    private DetalleFactura[] detalles;

    public Factura(int numero, LocalDate fecha, String nombrecliente) {
        this.numero = numero;
        this.fecha = fecha;
        this.nombrecliente = nombrecliente;
        this.detalles = new DetalleFactura[10];
    }


    public int getNumero() {
        return numero;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getNombrecliente() {
        return nombrecliente;
    }

    public DetalleFactura[] getDetalles() {
        return detalles;
    }


    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setNombrecliente(String nombrecliente) {
        this.nombrecliente = nombrecliente;
    }

    public void setDetalles(DetalleFactura[] detalles) {
        this.detalles = detalles;
    }

    public double calculartotal(){
        double total = 0;
        for (DetalleFactura detalle:detalles){
            if (!(detalle==null)){
                total+=detalle.calcularsubtotal();
            }
        }
        return Math.round(total*100.00)/100.00;
    }

    public void addDetalle(DetalleFactura detalle){
        for (int i=0;i<detalles.length;i++){
            if (detalles[i]==null){
                detalles[i]=detalle;
                break;
            }
        }
    }

    @Override
    public String toString(){
        return "Numero: " + numero + "\n" +
       "Fecha: " + fecha + "\n" +
       "Cliente: " + nombrecliente + "\n"+
       "Total: "+calculartotal();
    }
}