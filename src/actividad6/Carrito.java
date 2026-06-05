package actividad6;

import java.util.ArrayList;
import java.util.List;

public class Carrito {
    
    private List<Producto> productos;

    public Carrito() {
       
        this.productos = new ArrayList<>();
    }

   
    public boolean agregarProducto(Producto nuevoProducto) {
        if (!productos.contains(nuevoProducto)) {
            productos.add(nuevoProducto); 
            System.out.println(" " + nuevoProducto.getNombre() + " agregado al carrito.");
            return true;
        } else {
            System.out.println(" El producto con ID " + nuevoProducto.getId() + " ya está en el carrito.");
            return false;
        }
    }

    
    public boolean eliminarProducto(Producto producto) {
        if (productos.remove(producto)) {
            System.out.println(" " + producto.getNombre() + " fue eliminado del carrito.");
            return true;
        }
        System.out.println(" No se pudo eliminar: el producto no existe.");
        return false;
    }

    public void mostrarCarrito() {
        System.out.println("\n--- COMPONENTES DEL CARRITO (Tamaño actual: " + productos.size() + ") ---");
        if (productos.isEmpty()) {
            System.out.println("El carrito está vacío.");
        } else {
            for (Producto p : productos) {
                System.out.println(p);
            }
        }
        System.out.println("--------------------------------------------------------\n");
    }
}
