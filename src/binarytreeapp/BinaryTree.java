package binarytreeapp;

/**
 * BinaryTree.java
 * ----------------
 * Implementación de un Árbol Binario de Búsqueda (BST) con operaciones básicas:
 * - insert
 * - inorder, preorder, postorder
 * - search
 * - delete
 *
 * Este archivo debe guardarse con el nombre: BinaryTree.java
 * Paquete: binarytreeapp
 */
public class BinaryTree {
    // Raíz del árbol (inicialmente null)
    private TreeNode root;

    // Constructor: crea un árbol vacío
    public BinaryTree() {
        this.root = null;
    }

    /* ---------------------- INSERCIÓN ---------------------- */
    /**
     * Inserta una clave en el BST (método público).
     * @param key entero a insertar
     */
    public void insert(int key) {
        root = insertRec(root, key);
    }

    /**
     * Inserción recursiva que respeta la propiedad del BST.
     * @param node subraíz donde intentar insertar
     * @param key valor a insertar
     * @return la (posible) nueva subraíz
     */
    private TreeNode insertRec(TreeNode node, int key) {
        // Si la posición está vacía, crear un nuevo nodo
        if (node == null) {
            return new TreeNode(key);
        }
        // Si el valor es menor, insertar en el subárbol izquierdo
        if (key < node.key) {
            node.left = insertRec(node.left, key);
        }
        // Si el valor es mayor, insertar en el subárbol derecho
        else if (key > node.key) {
            node.right = insertRec(node.right, key);
        }
        // Si es igual, por ahora no permitimos duplicados (se notifica)
        else {
            System.out.println("[insert] Elemento duplicado: " + key);
        }
        return node; // devolver la raíz del (sub)árbol
    }

    /* ---------------------- RECORRIDOS ---------------------- */
    /**
     * Recorrido inorden: izquierda, raíz, derecha
     */
    public void inorder() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(TreeNode node) {
        if (node != null) {
            inorderRec(node.left);
            System.out.print(node.key + " ");
            inorderRec(node.right);
        }
    }

    /**
     * Recorrido preorden: raíz, izquierda, derecha
     */
    public void preorder() {
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(TreeNode node) {
        if (node != null) {
            System.out.print(node.key + " ");
            preorderRec(node.left);
            preorderRec(node.right);
        }
    }

    /**
     * Recorrido postorden: izquierda, derecha, raíz
     */
    public void postorder() {
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(TreeNode node) {
        if (node != null) {
            postorderRec(node.left);
            postorderRec(node.right);
            System.out.print(node.key + " ");
        }
    }

    /* ---------------------- BÚSQUEDA ---------------------- */
    /**
     * Busca un valor en el BST.
     * @param key valor a buscar
     * @return true si se encuentra, false si no
     */
    public boolean search(int key) {
        return searchRec(root, key);
    }

    private boolean searchRec(TreeNode node, int key) {
        if (node == null) {
            return false; // no encontrado
        }
        if (node.key == key) {
            return true; // encontrado
        }
        // Decidir por cuál subárbol continuar
        return key < node.key ? searchRec(node.left, key) : searchRec(node.right, key);
    }

    /* ---------------------- ELIMINACIÓN ---------------------- */
    /**
     * Elimina una clave del BST (si existe).
     * @param key valor a eliminar
     */
    public void deleteKey(int key) {
        root = deleteRec(root, key);
    }

    /**
     * Eliminación recursiva. Maneja los tres casos:
     * 1) Nodo hoja
     * 2) Nodo con un hijo
     * 3) Nodo con dos hijos (usar sucesor inorder)
     */
    private TreeNode deleteRec(TreeNode node, int key) {
        // Si no existe el nodo, informar y devolver null
        if (node == null) {
            System.out.println("[delete] Elemento no encontrado: " + key);
            return null;
        }

        // Buscar recursivamente la clave
        if (key < node.key) {
            node.left = deleteRec(node.left, key);
        } else if (key > node.key) {
            node.right = deleteRec(node.right, key);
        } else {
            // Nodo encontrado
            // Caso 1 y 2: uno o ningún hijo
            if (node.left == null) return node.right;
            else if (node.right == null) return node.left;

            // Caso 3: dos hijos -> obtener sucesor inorder (mínimo del subárbol derecho)
            node.key = minValue(node.right);
            // Eliminar el sucesor inorder
            node.right = deleteRec(node.right, node.key);
        }
        return node;
    }

    /**
     * Encuentra el valor mínimo en el subárbol proporcionado.
     * @param node subraíz donde buscar el mínimo
     * @return valor mínimo
     */
    private int minValue(TreeNode node) {
        int minv = node.key;
        while (node.left != null) {
            minv = node.left.key;
            node = node.left;
        }
        return minv;
    }

    // Método auxiliar: verifica si el árbol está vacío
    public boolean isEmpty() {
        return root == null;
    }
}
