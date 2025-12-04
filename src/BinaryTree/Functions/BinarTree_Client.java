package BinaryTree.Functions;

public class BinarTree_Client {
    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();
        bt.Display();
        System.out.println(bt.max());
        System.out.println(bt.height());
        System.out.println(bt.find(4));
        System.out.println("Traversal");
        bt.PreOrder();
        System.out.println();
        bt.InOrder();
        System.out.println();
        bt.PostOrder();
        System.out.println("Level Order");
        bt.LevelOrder();
    }
}

