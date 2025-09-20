package binarytreeapp;

/**
 * TreeNode.java
 * ----------------
 * Clase que representa un nodo en un Árbol Binario de Búsqueda (BST).
 * Este archivo debe guardarse con el nombre: TreeNode.java
 * Paquete: binarytreeapp
 *
 * Estructura del nodo:
 * - key   : valor entero almacenado en el nodo
 * - left  : referencia al hijo izquierdo (null si no existe)
 * - right : referencia al hijo derecho (null si no existe)
 *
 * Nota: se dejaron los atributos con acceso por defecto (paquete) para
 * mantener el código simple para estudiantes. Si prefieres encapsulación,
 * podemos cambiar a atributos privados y agregar getters/setters.
 */
public class TreeNode {
    // Valor almacenado en el nodo
    int key;

    // Referencias a los hijos (izquierdo y derecho)
    TreeNode left;
    TreeNode right;

    /**
     * Constructor
     * @param key valor entero que almacenará el nodo
     */
    public TreeNode(int key) {
        this.key = key;    // asigna el valor al nodo
        this.left = null;  // inicialmente sin hijos
        this.right = null; // inicialmente sin hijos
    }

    /**
     * Método opcional para representar el nodo como cadena (útil para depuración)
     */
    @Override
    public String toString() {
        return "TreeNode{" + "key=" + key + '}';
    }
}
