public class Node {

    int value; //valor que tendra el nodo
    Node left; //nodo a la izquierda
    Node right; //nodo a la derecha

    //esta seria nuesra fabrica de hojitas 
    public Node(int value){
        this.value = value;//valor que tendra
        this.left = null;
        this.right = null;
    }


    
}
