public class Linkedlist {
    Node head;
    int count = 0;

    // adds an element in the linked list
    public void add(Object ele) {
        Node n = new Node(ele);
        if (head == null) {
            head = n;
            count++;
            return;
        }
        Node curr = head;
        while (curr.next != null)
            curr = curr.next;
        curr.next = n;
        count++;
    }

    // gives the size of the linked list
    public int size() {
        return count;
    }

    // gives true or false if the linkedlist is empty or not
    public boolean isEmpty() {
        return count == 0;
    }

    // display the elements from the linked list
    public void display() {
        Node curr = head;
        while (curr != null) {
            System.out.println(curr.ele);
            curr = curr.next;
        }
    }

    // can add element at first index

    public void addFirst(Object ele) {
        Node n = new Node(ele);
        n.next = head;
        head = n;
        count++;
    }

    // can add element at any index
    public void add(Object ele, int index) {
        if (index < 0 || index > size())
            throw new IndexOutOfBoundsException();
        if (index == 0) {
            addFirst(ele);
            return;
        }
        Node n = new Node(ele);
        Node curr = head;
        ;
        for (int i = 0; i < index; i++)
            curr = curr.next;
        n.next = curr.next;
        curr.next = n;
        count++;
    }

    // checks the element is present in the linked list or not
    public boolean contains(Object ele) {
        Node curr = head;
        while (curr != null) {
            if (curr.ele.equals(ele))
                return true;
            curr = curr.next;
        }
        return false;
    }

    // Removes elements from first index
    public void removeFirst() {
        head = head.next;
        count--;
    }

    // Removes element from eny index
    public void remove(int index) {
        if (index < 0 || index >= size())
            throw new IndexOutOfBoundsException();
        if (index == 0) {
            removeFirst();
            return;
        }
        Node curr = head;
        for (int i = 1; i < index; i++) {
            curr = curr.next;
        }
        curr.next = curr.next.next;
        count--;
    }

    // Reverse the linked list
    public void reverse() {
        Node curr = head;
        Node next = null;
        Node prev = null;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    // returns the object of given index
    public Object get(int index) {
        if (index < 0 || index >= size())
            throw new IndexOutOfBoundsException();
        Node curr = head;
        for (int i = 1; i < index; i++)
            curr = curr.next;
        return curr.ele;
    }

}