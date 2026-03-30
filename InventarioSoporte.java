/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inventariosoporte;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author aleja
 */
public class InventarioSoporte {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        HashMap<String, Integer> inventario = new HashMap<>();

        inventario.put("Procesador i5 12400f", 5);
        inventario.put("Memoria RAM 16GB DDR5", 12);
        inventario.put("SSD 1TB NVMe", 8);
        inventario.put("Tarjeta Madre B760", 4);

        System.out.println("--- Sistema de Inventario de Soporte Técnico ---");

        System.out.println("Lista actual de productos:");
        for (Map.Entry<String, Integer> entry : inventario.entrySet()) {
            System.out.println("Producto: " + entry.getKey() + " - Cantidad: " + entry.getValue());
        }

        String productoBuscar = "SSD 1TB NVMe";
        System.out.println("\nVerificando disponibilidad de: " + productoBuscar);
        if (inventario.containsKey(productoBuscar)) {
            System.out.println("Resultado: Contamos con " + inventario.get(productoBuscar) + " unidades.");
        } else {
            System.out.println("Resultado: Producto no encontrado.");
        }

        String eliminar = "Tarjeta Madre B760";
        if (inventario.containsKey(eliminar)) {
            inventario.remove(eliminar);
            System.out.println("\n[!] " + eliminar + " ha sido eliminado del sistema.");
        }

        System.out.println("\nResumen final del inventario:");
        System.out.println(inventario);
    }
    
}
