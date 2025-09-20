package binarytreeapp;

import java.util.Scanner;

/**
 * MenuApp.java
 * -------------
 * Clase que contiene el menú interactivo para manipular el BST desde la consola.
 * Está separada de la clase principal (MainApp) para mantener el código limpio
 * y favorecer la reutilización y las pruebas.
 *
 * Guardar como: MenuApp.java
 * Paquete: binarytreeapp
 */
public class MenuApp {
    // Instancia del árbol que se va a manipular
    private BinaryTree tree;
    // Scanner para leer la entrada del usuario
    private Scanner sc;

    // Constructor: inicializa el árbol y el Scanner
    public MenuApp() {
        this.tree = new BinaryTree();
        this.sc = new Scanner(System.in);
    }

    // Inicia el bucle del menú (se ejecuta hasta que el usuario ingresa 0)
    public void start() {
        int option = -1;
        while (option != 0) {
            printMenu();
            option = readInt("Seleccione una opción: ");

            switch (option) {
                case 1:
                    int value = readInt("Ingrese un número entero para insertar: ");
                    tree.insert(value);
                    break;
                case 2:
                    System.out.print("Inorden: ");
                    tree.inorder();
                    break;
                case 3:
                    System.out.print("Preorden: ");
                    tree.preorder();
                    break;
                case 4:
                    System.out.print("Postorden: ");
                    tree.postorder();
                    break;
                case 5:
                    int keyToSearch = readInt("Ingrese el número a buscar: ");
                    System.out.println(tree.search(keyToSearch) ? "Elemento encontrado." : "Elemento NO encontrado.");
                    break;
                case 6:
                    int keyToDelete = readInt("Ingrese el número a eliminar: ");
                    tree.deleteKey(keyToDelete);
                    break;
                case 0:
                    System.out.println("Saliendo. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente otra vez.");
            }
        }
    }

    // Muestra el menú por pantalla
    private void printMenu() {
        System.out.println("\n--- Menú Árbol Binario (BST) ---");
        System.out.println("1. Insertar nodo");
        System.out.println("2. Recorrido Inorden");
        System.out.println("3. Recorrido Preorden");
        System.out.println("4. Recorrido Postorden");
        System.out.println("5. Buscar elemento");
        System.out.println("6. Eliminar elemento");
        System.out.println("0. Salir");
    }

    // Lee un entero desde la consola de forma segura, repitiendo hasta que el usuario
    // ingrese un entero válido. Muestra el prompt pasado como parámetro.
    private int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = sc.nextLine();
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número entero.");
            }
        }
    }
}
