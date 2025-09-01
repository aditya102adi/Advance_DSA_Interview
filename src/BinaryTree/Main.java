package BinaryTree;
import com.sun.source.tree.Tree;

import java.util.*;
class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;

    TreeNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

}

class BinaryTree {
    TreeNode root;
    BinaryTree(int[] values) {

        TreeNode[] node = new TreeNode[values.length];

        for(int i=0; i<values.length; i++) {
            node[i] = new TreeNode(values[i]);
        }

        root = node[0];
        root.left = node[1];
        root.right = node[2];
        node[1].left = node[3];
        node[1].right = node[4];
        node[2].left = node[5];
        node[2].right = node[6];

    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //4,5,7,3,2,7,1
        String numbers = sc.nextLine();
        String[] num = numbers.split(",");

        int[] ans = new int[num.length];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = Integer.parseInt(num[i].trim());
        }

        BinaryTree tree = new BinaryTree(ans);

        //Print the tree
        System.out.println("Rood Node: "+tree.root.data);
        System.out.println("Left Child of root: "+tree.root.left.data);
        System.out.println("Right Child of root: "+ tree.root.right.data);
        System.out.println("Left Child of Node: "+tree.root.left.data + " : " + tree.root.left.left.data);
        System.out.println("Right Child of Node: " + tree.root.left.data + " : " + tree.root.left.right.data);
        System.out.println("Left Child of Node: " + tree.root.right.data + " : " + tree.root.right.left.data);
        System.out.println("Right Child of Node: " + tree.root.right.data+" : " + tree.root.right.right.data);
    }
}