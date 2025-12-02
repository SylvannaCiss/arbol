public class App {
    public static void main(String[] args) throws Exception {
        BinarySearchTree spaning_tree = new BinarySearchTree();
        
        int[] num = {10,7,11,5,1,0};
        for (int i : num) {
            spaning_tree.insert(i);
        }

        spaning_tree.printInOrder();
    }
}
