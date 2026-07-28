
package estructuradedatos;

import java.util.Scanner;

public class EstructuraDeDatos {

    public static void main(String[] args) {
        
        dinamico obj_lista = new dinamico();

        Scanner obj_teclado = new Scanner(System.in);
        System.out.println("escriba el nombre:");
        String nombre_cliente = obj_teclado.next();
        System.out.println("escriba la cedula:");
        String cedula_cliente = obj_teclado.next();

        Cliente_modelo obj_cliente_nuevo = new Cliente_modelo(nombre_cliente, cedula_cliente);
        obj_lista.agregar_cliente(obj_cliente_nuevo);

        Estatico.imprimir_datos();
        
  
    }
    
}
