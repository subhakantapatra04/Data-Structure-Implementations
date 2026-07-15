import java.util.ArrayDeque;
import java.util.Queue;

public class BST {
    Node root;
    int count = 0;
    boolean flag = true;

    public boolean add(int key) {
        root = add(key, root);
        return flag;
    }

    public Node add(int key, Node n) {
        if (n == null) {
            n = new Node(key);
            count++;
            return n;
        }
        if (key < n.key)
            n.left = add(key, n.left);
        else if (key > n.key)
            n.right = add(key, n.right);
        else
            flag = false;
        return n;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public void post_order() {
        post_order(root);
    }

    public void pre_order() {
        pre_order(root);
    }

    public void in_order() {
        in_order(root);
    }

    public void post_order(Node n) {
        if (n == null)
            return;
        post_order(n.left);
        post_order(n.right);
        System.out.print(n.key + " ");
    }

    public void pre_order(Node n) {
        if (n == null)
            return;
        System.out.print(n.key + " ");
        pre_order(n.left);
        pre_order(n.right);
    }

    public void in_order(Node n) {
        if (n == null)
            return;
        in_order(n.left);
        System.out.print(n.key + " ");
        in_order(n.right);
    }

    public void level_order() {
        Queue<Node> q = new ArrayDeque<Node>();
        q.add(root);
        while (!q.isEmpty()) {
            Node n = q.poll();
            System.out.println(n.key + " ");
            if (n.left != null)
                q.add(n.left);
            if (n.right != null)
                q.add(n.right);
        }
    }

    public Node remove(int key, Node n) {
        if (n == null)
            return null;
        if (key < n.key)
            n.left = remove(key, n.next);
        else if (key > n.key)
            n.right = remove(key, n.right);
        else {
            if (n.left == null) {
                count--;
                return n.right;
            } else if (n.right == null) {
                count--;
                return n.left;
            } else {
                n.key = minEle(n.right);
                n.right = remove(n.key, n.right);
            }
        }
        return n;
    }

    public int minEle(Node n) {
        int key = n.key;
        while (n.left != null) {
            key = n.left.key;
            n = n.left;
        }
        return key;
    }

    public void remove(int key) {
        remove(key, root);
    }

    public int maxEle(Node n) {
        int key = n.key;
        while (n.right != null) {
            key = n.right.key;
            n = n.right;
        }
        return key;
    }

    public int max() {
        return maxEle(root);
    }
}