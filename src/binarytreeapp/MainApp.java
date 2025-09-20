package binarytreeapp;

/**
 * MainApp.java
 * -------------
 * Clase principal que arranca la aplicación del Árbol Binario de Búsqueda (BST).
 * Contiene el método main y crea una instancia de MenuApp para ejecutar el menú.
 *
 * Guardar como: MainApp.java
 * Paquete: binarytreeapp
 */
public class MainApp {
    public static void main(String[] args) {
        System.out.println("=== Árbol Binario de Búsqueda (BST) - Aplicación ===");
        MenuApp app = new MenuApp(); // Crear el menú interactivo
        app.start(); // Iniciar la interacción con el usuario
    }
}

