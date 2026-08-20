public class DetalleFactura {
    private Producto producto;
    private Factura factura;
    private int cantidad;

    public DetalleFactura(Producto producto, Factura factura, int cantidad){
        this.producto = producto;
        this.factura = factura;
        this.cantidad = cantidad;

        producto.addDetalle(this);
        factura.addDetalle(this);
    }

    public double calcularsubtotal(){
        double subtotal = producto.getPreciobase()*cantidad;
        return Math.round(subtotal*100.00)/100.00;
    }

    public Producto getProducto() {
    return producto;
}

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override

    public String toString(){
        return "Detalle: "+
               "\n Factura:"+ factura.getNumero()+
               "\n Producto:"+ producto.getNombre()+
               "\n Precio:"+ producto.getPreciobase()+
               "\n Cantidad:"+ cantidad;



    }



    
}
