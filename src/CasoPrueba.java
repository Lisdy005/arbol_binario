import org.w3c.dom.ls.LSOutput;

public class CasoPrueba {
    public static void main(String[] args) {
        // Estructura: A (raíz)
        //            /    \
        //           B      C
        //         /   \      \
        //        D     E      F

        // Nodos hoja
        Node<String> nodeD = new Node<>("D");
        Node<String> nodeE = new Node<>("E");
        Node<String> nodeF = new Node<>("F");

        // Nodos internos
        Node<String> nodeB = new Node<>("B");
        nodeB.setLeft(nodeD);
        nodeB.setRight(nodeE);

        Node<String> nodeC = new Node<>("C");
        nodeC.setRight(nodeF); // C solo tiene hijo derecho (F)

        // Nodo raíz
        Node<String> root = new Node<>("A");
        root.setLeft(nodeB);
        root.setRight(nodeC);

        // Instancia del árbol
        BinaryTree<String> tree = new BinaryTree<>();

        // Probar los diferentes recorridos
        System.out.println("1. RECORRIDO PREORDEN (Raíz, Izquierdo, Derecho):");
        System.out.print("   Resultado: ");
        tree.preorder(root);
        System.out.println("\n   Esperado: A B D E C F\n");

        System.out.println("2. RECORRIDO INORDEN (Izquierdo, Raíz, Derecho):");
        System.out.print("   Resultado: ");
        tree.inorder(root);
        System.out.println("\n   Esperado: D B E A C F\n");

        System.out.println("3. RECORRIDO POSORDEN (Izquierdo, Derecho, Raíz):");
        System.out.print("   Resultado: ");
        tree.postorder(root);
        System.out.println("\n   Esperado: D E B F C A");

    }
}