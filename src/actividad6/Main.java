package actividad6;

public class Main {
    public static void main(String[] args) {
        Carrito miCarrito = new Carrito();

        Producto p1 = new Producto(101, "Laptop ASUS", 899.99);
        Producto p2 = new Producto(102, "Mouse Logi", 25.50);
        Producto p3 = new Producto(103, "Teclado Mecánico", 75.00);

        Producto p4 = new Producto(101, "Laptop ASUS (Duplicada)", 899.99);

        System.out.println("--- 1. Añadiendo productos al carrito ---");
        miCarrito.agregarProducto(p1);
        miCarrito.agregarProducto(p2);
        miCarrito.agregarProducto(p3);

        miCarrito.mostrarCarrito();

        System.out.println("--- 2. Intentando añadir un producto duplicado (Mismo ID) ---");

        miCarrito.agregarProducto(p4);

        System.out.println("\n--- 3. Eliminando un producto del carrito ---");

        miCarrito.eliminarProducto(p2);

        miCarrito.mostrarCarrito();
    }
}
