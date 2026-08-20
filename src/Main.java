import java.time.LocalDate;
public class Main {
    public static void main(String[] args){
        Producto shampoo = new Producto("A103","Shampoo",65.50);
        Producto galletas = new Producto("B227","Galletas",37.99);
        Producto pan = new Producto("C293","Pan",45.20);
        Producto jugo = new Producto("D192","Jugo",15.45);
        Producto[] productos = {shampoo,galletas,pan,jugo};     


        Factura factura1 = new Factura(1,LocalDate.of(2026,3,20),"Juan Perez");
        Factura factura2 = new Factura(2,LocalDate.of(2025,7,15),"Emilio Gonzalez");
        Factura factura3 = new Factura(3,LocalDate.of(2024,9,8),"Sofia Castro");
        Factura[] facturas = {factura1,factura2,factura3};

        DetalleFactura detalle1 = new DetalleFactura(shampoo, factura2, 3);
        DetalleFactura detalle2 = new DetalleFactura(galletas, factura1, 5);
        DetalleFactura detalle3 = new DetalleFactura(pan, factura3, 2);
        DetalleFactura detalle4 = new DetalleFactura(jugo, factura1, 4);
        DetalleFactura detalle5 = new DetalleFactura(shampoo, factura3, 1);
        DetalleFactura detalle6 = new DetalleFactura(galletas, factura2, 6);
        DetalleFactura detalle7 = new DetalleFactura(pan, factura1, 3);
        DetalleFactura detalle8 = new DetalleFactura(jugo, factura2, 8);

        DetalleFactura[] detalles = {
            detalle1,
            detalle2,
            detalle3,
            detalle4,
            detalle5,
            detalle6,
            detalle7,
            detalle8};

        System.out.println("Total Factura 1:"+factura1.calculartotal());
        System.out.println("Total Factura 2:"+factura2.calculartotal());
        System.out.println("Total Factura 3:"+factura3.calculartotal());


        Producto menor = productos[0];
        for (Producto producto: productos){
            if (producto.calcularingresototal()<menor.calcularingresototal()){
                menor=producto;
            }
        }
        System.out.println("------------------------------");
        System.out.println("PRODUCTO QUE MENOS HA GENERADO");
        System.out.println(menor);


        Factura mayor = facturas[0];
        for (Factura factura: facturas){
            if (factura.calculartotal()>mayor.calculartotal()){
                mayor=factura;
            }
        }
        System.out.println("------------------------------");
        System.out.println("FACTURA MÁS GRANDE");
        System.out.println(mayor);




        
    }
}
