import java.util.EmptyStackException;

public class StackusingArrayList {
    private Object[] arr = new Object[5];
    private int count = 0;

    public void push(Object ele) {
        if (count >= arr.length)
            increase();
        arr[count] = ele;
        count++;
    }

    public void increase() {
        Object[] temp = new Object[arr.length + 3];
        for (int i = 0; i < arr.length; i++) {
            temp[i] = arr[i];
        }
        arr = temp;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public Object peek() {
        if (isEmpty())
            return new EmptyStackException();
        return arr[size() - 1];
    }

    public Object pop() {
        if (isEmpty())
            throw new EmptyStackException();
        Object ele = arr[--count];
        arr[count] = null;
        return ele;
    }
}