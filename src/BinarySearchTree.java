public class BinarySearchTree {

    private Node root;//raíz del arbol BST

    //======================================
    /*Método publico para insertar */
    //======================================

    public void insert(int value){
        //invocación recursiva para saber donde se coloca el nuevo nodo
        root = insertRecrusive(root, value);
    }

    private Node insertRecrusive(Node current, int valor){
        ///caso base, cuando current sea null, entonces aqui se crea un nuevo nodo
        if (current==null) {
            return new Node(valor);
        }

        //SI EL VALOR ES MENOR QUE EL VALOR ACTUAL VAMOS AL SUBARBOL IZQUIERDO
        if (valor<current.value) {
            current.left = insertRecrusive(current.left, valor);
        }

        //SI EL VALOR ES MAYOR QUE EL VALOR ACTUAL VAMOS AL SUBARBOL IZQUIERDO
        else if (valor>current.value) {
            current.right = insertRecrusive(current.right, valor);
        }

        //cuando los valores son iguales, no se hace nada
        return current;
    }

    public void printInOrder(){
        printInOrderRecursive(root);
    }

    private void printInOrderRecursive(Node current){
        if (current != null) {
            //Recorrer la parte izquierda
            printInOrderRecursive(current.left);
            System.out.print(current.value+" ");
            printInOrderRecursive(current.right);
        }
    }
}