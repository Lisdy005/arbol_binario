public class BinaryTree<E> {

    // Recorrido PreOrden (Raíz, Izquierdo, Derecho)
    public void preorder(Node<E> root) {
        if (root == null) {
            return;
        }

        // Visitamos el nodo actual
        System.out.print(root.getValue() + " ");
        // Recorremos el subarbol izquierdo
        preorder(root.getLeft());
        // Recorremos el subarbol derecho
        preorder(root.getRight());

    }

    // Recorrido InOrden (Izquierdo, Raíz, Derecho)
    public void inorder(Node<E> root) {
        if (root == null) {
            return;
        }

        // Recorremos el subarbol izquierdo
        inorder(root.getLeft());
        // Visitamos el nodo actual
        System.out.print(root.getValue() + " ");
        // Recorremos el subarbol derecho
        inorder(root.getRight());

    }

    // Recorrido PosOrden (Izquierdo, Derecho, Raíz)
    public void postorder(Node<E> root) {
        if (root == null) {
            return;
        }

        // Recorremos el subarbol izquierdo
        postorder(root.getLeft());
        // Recorremos el subarbol derecho
        postorder(root.getRight());
        // Visitamos el nodo actual
        System.out.print(root.getValue() + " ");

    }
}