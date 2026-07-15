public class ArrayList {
    private Object[] o = new Object[10];
    private int count = 0;

    public void add(Object ele) {
        if (count == o.length)
            increase();
        o[count++] = ele;
    }

    public void increase() {
        Object[] a = new Object[o.length + 5];
        for (int i = 0; i < o.length; i++) {
            a[i] = o[i];
            o = a;
        }
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public Object get(int index) {
        if (index < 0 || index >= size())
            throw new IndexOutOfBoundsException();
        return o[index];
    }

    public void add(Object ele, int index) {
        if (index < 0 || index >= size())
            throw new IndexOutOfBoundsException();
        if (count == o.length)
            increase();
        for (int i = size() - 1; i >= index; i--) {
            o[i + 1] = o[i];
        }
        o[index] = ele;
        count++;
    }

    public void remove(int index) {
        if (index < 0 || index >= size())
            throw new IndexOutOfBoundsException();
        if (count == o.length)
            increase();
        for (int i = index; i < size(); i++)
            o[i] = o[i + 1];
        count--;
    }

    public boolean contains(Object ele) {
        for (int i = 0; i < size(); i++) {
            if (o[i].equals(ele))
                return true;
        }
        return false;
    }

    public void set(Object ele, int index) {
        o[index] = ele;
    }
}