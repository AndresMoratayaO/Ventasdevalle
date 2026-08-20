public class Producto{
    private String codigo;
    private String nombre;
    private double preciobase;
    private DetalleFactura[] detalles;

    public Producto(String codigo, String nombre, double preciobase) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.preciobase = preciobase;
        this.detalles = new DetalleFactura[10];
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPreciobase() {
        return preciobase;
    }

    public DetalleFactura[] getDetalles() {
        return detalles;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPreciobase(double preciobase) {
        this.preciobase = preciobase;
    }

    public void setDetalles(DetalleFactura[] detalles) {
        this.detalles = detalles;
    }

    public double calcularingresototal(){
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
        return "Codigo: " + codigo + "\n" +
       "Nombre: " + nombre + "\n" +
       "Precio base: " + preciobase + "\n"+
       "Ingreso total: "+calcularingresototal();
    }

}

