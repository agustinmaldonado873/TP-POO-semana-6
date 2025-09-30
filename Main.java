package tp;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Inventario inv = new Inventario();

        // Cargar datos
        inv.agregar(new Producto("P001", "Arroz", 1200.0, 50, CategoriaProducto.ALIMENTOS));
        inv.agregar(new Producto("P002", "TV 43\"", 250000.0, 8, CategoriaProducto.ELECTRONICA));
        inv.agregar(new Producto("P003", "Remera", 8000.0, 30, CategoriaProducto.ROPA));
        inv.agregar(new Producto("P004", "Licuadora", 45000.0, 12, CategoriaProducto.HOGAR));
        inv.agregar(new Producto("P005", "Yerba", 2500.0, 50, CategoriaProducto.ALIMENTOS));

        System.out.println("=== LISTA COMPLETA ===");
        inv.listar();

        System.out.println("\n=== BUSCAR POR ID (P003) ===");
        System.out.println(inv.buscarPorId("P003"));

        System.out.println("\n=== FILTRAR POR CATEGORIA (ALIMENTOS) ===");
        ArrayList<Producto> alimentos = inv.filtrarPorCategoria(CategoriaProducto.ALIMENTOS);
        for (Producto p : alimentos) System.out.println(p);

        System.out.println("\n=== ACTUALIZAR STOCK (P002 → 15) ===");
        inv.actualizarStock("P002", 15);
        System.out.println(inv.buscarPorId("P002"));

        System.out.println("\n=== STOCK TOTAL ===");
        System.out.println(inv.stockTotal());

        System.out.println("\n=== PRODUCTOS CON MAS STOCK ===");
        System.out.println(inv.productosConMasStock());

        System.out.println("\n=== FILTRAR POR PRECIO (1000 a 10000) ===");
        for (Producto p : inv.filtrarPorPrecio(1000, 10000)) System.out.println(p);

        System.out.println("\n=== ELIMINAR POR ID (P004) ===");
        System.out.println("Eliminado: " + inv.eliminarPorId("P004"));
        inv.listar();
    }
}
