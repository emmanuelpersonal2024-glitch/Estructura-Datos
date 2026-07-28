
package estructuradedatos;

import java.util.Scanner;

public class EstructuraDeDatos {

    public static void main(String[] args) {
        
        System.out.println("------ARREGLOS DINAMICOS------");
        Scanner obj_teclado = new Scanner(System.in);
        System.out.println("escriba el nombre:");
        String nombre = obj_teclado.next();
        System.out.println("escriba la cedula:");
        String cedula = obj_teclado.next();

        Cliente_modelo obj_cliente = new Cliente_modelo(nombre, cedula);
        
        dinamico obj_lista = new dinamico();
        
        obj_lista.agregar_cliente(obj_cliente);
        obj_lista.ver_info();
        
        System.out.println("Buscar cliente");
        System.out.println("Escriba la cedula");
        cedula = obj_teclado.next();
        
        // --- AQUÍ COLOCAMOS EL CÓDIGO DE BÚSQUEDA ---
        if(obj_lista.buscar_cliente(obj_cliente)){
            System.out.println("¡El cliente sí existe en la lista!");
        } else {
            System.out.println("El cliente no fue encontrado.");
        }
        // --------------------------------------------

        // 1. Contar cuántos clientes hay en la lista
        int totalClientes = obj_lista.contar_cliente();
        System.out.println("Total de clientes en la lista: " + totalClientes);

        // 2. Comprobar si la lista está vacía
        boolean vacia = obj_lista.esta_vacia();
        System.out.println("¿La lista está vacía?: " + vacia);

        // 3. Encontrar la posición (índice) de un cliente específico en la lista
        int posicion = obj_lista.encontrar_cliente(obj_cliente);
        System.out.println("El cliente recién agregado está en la posición: " + posicion);

        // 4. Eliminar a un cliente
        System.out.println("Eliminando el cliente...");
        obj_lista.eliminar_cliente(obj_cliente);
        System.out.println("Total de clientes después de eliminar: " + obj_lista.contar_cliente());

        // 5. Limpiar toda la lista
        obj_lista.limpiar_cliente();

        

        
        
    }
    
}
