package BinaryTree.Functions;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BinaryTree {
    class Node{
        int item;
        Node left;
        Node right;
    }
    private Node root;
    Scanner sc = new Scanner(System.in);
    public BinaryTree(){
        root = CreateTree();
    }
    private Node CreateTree(){
        int val = sc.nextInt();
        Node nn = new Node();
        nn.item = val;
        boolean hlc = sc.nextBoolean();
        if(hlc){
            nn.left = CreateTree();
        }
        boolean hrc = sc.nextBoolean();
        if(hrc){
            nn.right = CreateTree();
        }
        return nn;
    }
    public void Display(){
        Display(root);
    }
    private void Display(Node nn){
        if(nn==null) return;
        String s = "<--"+nn.item+"-->";
        if(nn.left!=null){
            s = nn.left.item + s;
        }else{
            s = "."+s;
        }
        if(nn.right!=null){
            s = s + nn.right.item;
        }else{
            s = s + ".";
        }
        System.out.println(s);
        Display(nn.left);
        Display(nn.right);
    }

    public int max(){
        return max(root);
    }
    private int max(Node nn){
        if(nn==null){
            return -1;
        }
        int maxLeft = max(nn.left);
        int maxRight = max(nn.right);
        return Math.max(nn.item,Math.max(maxLeft,maxRight));
    }
    public boolean find(int item){
        return find(root,item);
    }
    private boolean find(Node nn, int item){
        if(nn==null) return false;
        if(nn.item==item){
            return true;
        }
        boolean leftFind = find(nn.left,item);
        boolean leftright = find(nn.right,item);
        return leftFind || leftright;

    }
    public int height(){
        return height(root);
    }
    private int height(Node nn){
        if(nn==null){
            return -1;
        }
        int heightLeft = height(nn.left);
        int heightRight = height(nn.right);
        return Math.max(heightLeft,heightRight)+1;
    }
    public void PreOrder(){
        PreOrder(root);
    }
    private void PreOrder(Node nn){
        if(nn==null){
            return;
        }
        System.out.print(nn.item+" ");
        PreOrder(nn.left);
        PreOrder(nn.right);
    }
    public void InOrder(){
        InOrder(root);
    }
    private void InOrder(Node nn){
        if(nn==null){
            return;
        }
        InOrder(nn.left);
        System.out.print(nn.item+" ");
        InOrder(nn.right);
    }
    public void PostOrder(){
        PostOrder(root);
    }
    private void PostOrder(Node nn){
        if(nn==null){
            return;
        }
        PostOrder(nn.left);
        PostOrder(nn.right);
        System.out.print(nn.item+" ");
    }
    public void LevelOrder(){
        LevelOrder(root);
    }
    private void LevelOrder(Node nn){
        Queue<Node> q = new LinkedList<>();
        q.add(nn);
        while (!q.isEmpty()){
            Node pq = q.poll();
            System.out.print(pq.item+" ");
            if(pq.left!=null){
                q.add(pq.left);
            }
            if(pq.right!=null){
                q.add(pq.right);
            }
        }
    }

}
