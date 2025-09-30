package tp;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private ArrayList<Producto> productos = new ArrayList<>();

    // 1) Agregar
    public void agregar(Producto p) {
        if (p != null) productos.add(p);
    }

    // 2) Listar
    public void listar() {
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    // 3) Buscar por ID
    public Producto buscarPorId(String id) {
        for (Producto p : productos) {
            if (p.getId().equalsIgnoreCase(id)) return p;
        }
        return null;
    }

    // 4) Filtrar por categoría
    public ArrayList<Producto> filtrarPorCategoria(CategoriaProducto categoria) {
        ArrayList<Producto> res = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getCategoria() == categoria) res.add(p);
        }
        return res;
    }

    // 5) Eliminar por ID
    public boolean eliminarPorId(String id) {
        Producto x = buscarPorId(id);
        return x != null && productos.remove(x);
    }

    // 6) Actualizar stock
    public boolean actualizarStock(String id, int nuevoStock) {
        Producto p = buscarPorId(id);
        if (p == null) return false;
        p.setStock(nuevoStock);
        return true;
    }

    // 7) Stock total
    public int stockTotal() {
        int total = 0;
        for (Producto p : productos) total += p.getStock();
        return total;
    }

    // 8) Productos con más stock (empates incluidos)
    public ArrayList<Producto> productosConMasStock() {
        ArrayList<Producto> maximos = new ArrayList<>();
        int max = -1;
        for (Producto p : productos) {
            if (p.getStock() == max) {
                maximos.add(p);
            } else if (p.getStock() > max) {
                max = p.getStock();
                maximos.clear();
                maximos.add(p);
            }
        }
        return maximos;
    }

    // 9) Filtrar por rango de precio
    public ArrayList<Producto> filtrarPorPrecio(double min, double max) {
        ArrayList<Producto> res = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getPrecio() >= min && p.getPrecio() <= max) res.add(p);
        }
        return res;
    }

    // (Opcional) Ver productos como lista inmutable
    public List<Producto> verProductos() {
        return List.copyOf(productos);
    }
}
