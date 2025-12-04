package BinaryTree.Indroduction;

import java.util.Scanner;

public class BinaryTree {
    class Node {
        int item;
        Node left;
        Node right;
    }

    private Node root;
    Scanner sc = new Scanner(System.in);

    public BinaryTree() {
        root = CreateTree();
    }

    private Node CreateTree() {
        int val = sc.nextInt();
        Node nn = new Node();
        nn.item = val;
        boolean hlc = sc.nextBoolean();
        if (hlc) {
            nn.left = CreateTree();
        }
        boolean hrc = sc.nextBoolean();
        if (hrc) {
            nn.right = CreateTree();
        }
        return nn;
    }
    public void Display(){
        Display(root);
    }

    private void Display(Node nn) {
        if(nn==null) return;
        String s = "";
        s += "<--" + nn.item + "-->";
        if (nn.left != null) {
            s = nn.left.item + s;
        } else {
            s = "." + s;
        }
        if (nn.right != null) {
            s = s + nn.right.item;
        } else {
            s = s + ".";
        }
        System.out.println(s);
        Display(nn.left);
        Display(nn.right);
    }
}
