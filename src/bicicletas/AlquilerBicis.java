/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bicicletas;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author Sergi
 */
public class AlquilerBicis {
    
    static Scanner scanner = new Scanner(System.in);
    static double precioBase = 20.00;
    
    static Empleado empleado;
    static ArrayList<Cliente> clientes = new ArrayList<>();
    static ArrayList<Bicicleta> bicicletas = new ArrayList<>();


    public static void main (String[] args){
        
        lineas();
        System.out.println("Introduce el nombre:");
        String nombre = scanner.nextLine();

        System.out.println("Introduce el apellido:");
        String apellido = scanner.nextLine();

        empleado = new Empleado(nombre, apellido);

        lineas();

        puntos();
        System.out.println("Bienvenido/a " + empleado.getNombre() + empleado.getApellido());
        puntos();

        int opc;

        do{
            mostrarMenu();
            System.out.println("Introduce opcion:");
            opc = scanner.nextInt();
            
            switch(opc){
                case 1: altaBicicleta(); break;
                case 2: altaCliente(); break;
                case 3: realizarAlquiler(); break;
                case 4:
                    scanner.nextLine();
                    System.out.println("DNI:");
                    String dni = scanner.nextLine();
                    mostrarCliente(dni); break;
                case 5: 
                    scanner.nextLine();
                    System.out.println("Id bici:");
                    String id = scanner.nextLine();
                    finalzarAlquiler(id); break;
                case 6: System.out.println("Adios!"); break;
                default: System.out.println("Fuera rango!"); break;

            }
        }while(opc != 6);
    }
    
    public static void mostrarMenu(){
        lineas();
        System.out.println("1-Dar de alta bicicleta:");
        System.out.println("2-Registrar cliente:");
        System.out.println("3-Realizar alquiler");
        System.out.println("4-Mostrar datos de un cliente:");
        System.out.println("5-Finalizar alquiler:");
        System.out.println("6-Salir");
        lineas();
        puntos();
        System.out.println("Bicis:");
        for(Bicicleta bicis: bicicletas){
            System.out.println("Id: " + bicis.getId() + ", Disp: " + bicis.isDisponible());
        }
        puntos();
    }
    
    public static void altaBicicleta(){
        scanner.nextLine();
        
        System.out.println("Id:");
        String id = scanner.nextLine();
        System.out.println("Tipo:");
        String tipo = scanner.nextLine();
        System.out.println("Disponible:");
        boolean disponible = scanner.nextBoolean();
        
        bicicletas.add(new Bicicleta(id, tipo, disponible));
        System.out.println("Exito!");
    }
    
    public static void altaCliente(){
        scanner.nextLine();
        
        System.out.println("Nombre:");
        String nombre = scanner.nextLine();
        System.out.println("DNI:");
        String dni = scanner.nextLine();
        
        clientes.add(new Cliente(nombre, dni));
        System.out.println("Exito!");
    }
    
    public static void realizarAlquiler(){
        scanner.nextLine();
        System.out.println("DNI cliente:");
        String dni = scanner.nextLine();
        Cliente cliente = buscarCliente(dni); 
        if(cliente == null){return;}
        
        System.out.println("Id bici:");
        String id = scanner.nextLine();
        Bicicleta bicicleta = buscarBici(id);
        if(bicicleta == null){return;}
        
        System.out.println("Horas:");
        int horas = scanner.nextInt();
        
        cliente.getAlquiler().add(new Alquiler(bicicleta, horas, precioBase));
        bicicleta.setDisponible(false);
        
        System.out.println("Exito!");
    }
    
    public static void mostrarCliente(String dni){
        
        Cliente cliente = buscarCliente(dni); 
        if(cliente == null){return;}
        
        System.out.println(cliente.toString());

    }
    public static void finalzarAlquiler(String idBici){
        
        Bicicleta bicicleta = buscarBici(idBici);
        if(bicicleta == null){return;}
        
        bicicleta.setDisponible(true);
        System.out.println("Exito!");
    }
    
    //Metodos extras
    
    public static Cliente buscarCliente(String dni){

        for(Cliente cliente: clientes){
            if(cliente.getDni().equals(dni)){
                return cliente;
            }
        }
        System.out.println("No se ha encontrado " + dni);
        return null; 
    }
    
    public static Bicicleta buscarBici(String id){
        
        for(Bicicleta bicicleta: bicicletas){
            if(bicicleta.getId().equals(id)){
                return bicicleta;
            }
        }
        System.out.println("No se ha encontrado " + id);
        return null; 
    }
    
    //Extra
    public static void puntos(){
        System.out.println(".............................................");
    }
    
    public static void lineas(){
        System.out.println("---------------------------------------------");
    }
}
