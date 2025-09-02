// Importa la clase Scanner del paquete java.util para leer entrada del usuario
import java.util.Scanner;

// Define la clase principal del programa
public class DistribuidoraAlimentos {
    // Método principal que ejecuta el programa
    public static void main(String[] args) {
        // Crea una instancia de Scanner para leer entrada desde la consola
        Scanner scanner = new Scanner(System.in);
        
        // Comentario: Sección para capturar datos del vehículo
        // Datos del vehículo (parte a)
        
        // Imprime el encabezado del sistema
        System.out.println("=== SISTEMA DE DISTRIBUCIÓN DE ALIMENTOS ===");

        // Solicita al usuario que ingrese datos personales
        System.out.println("Ingrese los datos del usuario:");

        // Pide y lee el nombre del usuario
        System.out.print("Nombre: ");          // Muestra prompt sin salto de línea
        String nombre = scanner.nextLine();    // Lee toda la línea como String

        // Pide y lee la edad del usuario
        System.out.print("Edad: ");            // Muestra prompt para edad
        int edad = scanner.nextInt();          // Lee un número entero (edad)
        scanner.nextLine();                    // Consume el salto de línea residual del nextInt()

        // Sección para datos del vehículo
        System.out.println("Ingrese los datos del vehículo:");
        
        // Pide y lee la marca del vehículo
        System.out.print("Marca: ");           // Prompt para marca
        String marca = scanner.nextLine();     // Lee marca como String
        
        // Pide y lee el modelo del vehículo
        System.out.print("Modelo: ");          // Prompt para modelo
        String modelo = scanner.nextLine();    // Lee modelo como String
        
        // Pide y lee la cilindrada del vehículo
        System.out.print("Cilindrada: ");      // Prompt para cilindrada
        String cilindrada = scanner.nextLine(); // Lee cilindrada como String
        
        // Pide y lee el tipo de combustible
        System.out.print("Tipo de Combustible: "); // Prompt para combustible
        String combustible = scanner.nextLine();   // Lee combustible como String
        
        // Pide y lee la capacidad de pasajeros
        System.out.print("Capacidad en pasajeros: "); // Prompt para capacidad
        int pasajeros = scanner.nextInt();           // Lee número entero de pasajeros
        
        // Sección para cálculo de costos de envío
        // Cálculo de despacho (parte adicional)
        System.out.println("\n=== CÁLCULO DE DESPACHO ==="); // Encabezado con salto de línea
        
        // Pide y lee el monto total de la compra
        System.out.print("Ingrese el monto total de la compra: "); // Prompt para monto
        int montoCompra = scanner.nextInt();                       // Lee monto como entero
        
        // Pide y lee la distancia de envío
        System.out.print("Ingrese la distancia en km: "); // Prompt para distancia
        int distancia = scanner.nextInt();                // Lee distancia como entero
        
        // Calcula el costo de despacho llamando al método calcularCostoDespacho
        int costoDespacho = calcularCostoDespacho(montoCompra, distancia);
        
        // Sección de visualización de resultados
        // Mostrar resultados
        System.out.println("\n=== RESULTADOS ==="); // Encabezado de resultados
        
        // Muestra información del usuario (con error tipográfico en "Uusuario")
        System.out.println("Uusuario: " + nombre + " " + edad); // Concatenación de strings

        // Muestra la marca del vehículo ingresada
        System.out.println("La marca que ha ingresado es: " + marca); // Concatenación
        
        // Muestra el modelo del vehículo ingresado
        System.out.println("El modelo que ha ingresado es: " + modelo); // Concatenación
        
        // Muestra la cilindrada del vehículo ingresada
        System.out.println("La cilindrada que ha ingresado es: " + cilindrada); // Concatenación
        
        // Muestra el tipo de combustible ingresado
        System.out.println("El tipo de combustible es: " + combustible); // Concatenación
        
        // Muestra la capacidad de pasajeros
        System.out.println("Tiene una capacidad de " + pasajeros + " pasajeros"); // Concatenación
        
        // Muestra el costo calculado de despacho
        System.out.println("\nEl costo de despacho es: $" + costoDespacho); // Concatenación con $
        
        // Muestra el total a pagar (compra + despacho)
        System.out.println("Total a pagar: $" + (montoCompra + costoDespacho)); // Suma y concatenación
        
        // Cierra el scanner para liberar recursos del sistema
        scanner.close();
    }
    
    // Método estático para calcular el costo de despacho basado en monto y distancia
    public static int calcularCostoDespacho(int montoCompra, int distancia) {
        // Primera condición: si el monto es mayor a 50,000
        if (montoCompra > 50000) {
            // Subcondición: si la distancia es menor o igual a 20km
            if (distancia <= 20) {
                return 0; // Despacho gratis dentro de 20km
            } else {
                // Calcula costo a $150 por km para distancias mayores a 20km
                return 150 * distancia; // Asumiendo $150/km para >20km
            }
        } 
        // Segunda condición: monto entre 25,000 y 49,999
        else if (montoCompra >= 25000 && montoCompra <= 49999) {
            // Calcula costo a $150 por km sin excepciones
            return 150 * distancia;
        } 
        // Condición por defecto: montos menores a 25,000
        else {
            // Calcula costo a $300 por km (tarifa estándar)
            return 300 * distancia;
        }
    }
}