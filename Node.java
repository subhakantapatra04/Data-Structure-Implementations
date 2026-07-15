public class Node {
    Object ele;
    Node next;
    Node prev;
    int key;
    Node left;
    Node right;

    Node(int key) {
        this.key = key;
    }

    public Node(int key, Node left, Node right) {
        this.key = key;
        this.left = left;
        this.right = right;
    }

    Node(Object ele) {
        this.ele = ele;
    }

    public Node(Object ele, Node next, Node prev) {
        this.ele = ele;
        this.next = next;
        this.prev = prev;
    }
}