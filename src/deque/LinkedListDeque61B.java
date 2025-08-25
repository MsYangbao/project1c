package deque;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList; // import the ArrayList class

public class LinkedListDeque61B<T> implements Deque61B<T>{
    @Override
    public Iterator<T> iterator() {
        return new LinkedListIterator();
    }
    private class LinkedListIterator implements Iterator<T> {
        private int wizPos;
        public LinkedListIterator() {
            wizPos = 0;
        }
        @Override
        public boolean hasNext() {
            if (wizPos < size) return true;
            return false;
        }

        @Override
        public T next() {
            T returnItem = null;
            if (hasNext()) {
                int i = 0;
                Node p = sentinel;
                while (i <= wizPos) {
                    p = p.next;
                    i++;
                }
                wizPos += 1;
                returnItem = p.value;
            }
            return returnItem;
        }
    }

    private class Node {
        public Node prev;
        public Node next;
        public T value;
        public Node(T i, Node p, Node n) {
            value = i;
            prev = p;
            next = n;
        }
    }
    private Node sentinel;
    private int size;

    public LinkedListDeque61B() {
        sentinel = new Node(null, null,null);
        sentinel.next = sentinel;
        sentinel.prev = sentinel;
        size = 0;
    }
    @Override
    public void addFirst(T x) {
        Node newFirst = new Node(x, sentinel, sentinel.next);
        sentinel.next.prev = newFirst;
        sentinel.next = newFirst;
        size = size + 1;
    }

    @Override
    public void addLast(T x) {
        Node newLast = new Node(x, sentinel.prev,sentinel);
        sentinel.prev.next = newLast;
        sentinel.prev = newLast;
        size = size + 1;
    }

    @Override
    public List<T> toList() {
        List<T> returnList = new ArrayList<>();
        if (this.size == 0) return returnList;
        Node p = sentinel.next;
        while (p!=null && p != sentinel) {
            returnList.add(p.value);
            p = p.next;
        }
        return returnList;
    }

    @Override
    public boolean isEmpty() {
        if (size == 0) return true;
        return false;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public T removeFirst() {
        if (size == 0) return null;
        Node first = sentinel.next;
        sentinel.next = first.next;
        if (first.next != sentinel) {
            first.next.prev = sentinel;
        }
        first.prev = null;
        first.next = null;
        size = size - 1;
        return first.value;
    }

    @Override
    public T removeLast() {
        if (size == 0) return null;
        Node last = sentinel.prev;
        T returnVal = last.value;
        last.prev.next = sentinel;
        sentinel.prev = last.prev;
        size = size - 1;
        return returnVal;
    }

    @Override
    public T get(int index) {
        if (index + 1 > this.size || index < 0) return null;
        int i = -1;
        Node p = sentinel;
        while (i < index) {
            i = i + 1;
            p = p.next;
        }
        return p.value;
    }

    public Node getNodeRecursive(int index) {
        if (size == 0) return null;
        if (index == 0) return sentinel.next;
        if (index > 0 && index < size) return getNodeRecursive(index - 1).next;
        return null;
    }

    @Override
    public T getRecursive(int index) {
        if (size == 0) return null;
        if (index == 0) return sentinel.next.value;
        if (index > 0 && index < size) return getNodeRecursive(index).value;
        return null;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj instanceof LinkedListDeque61B<?> objList) {
            if (this.size != objList.size) return false;
            for (int i = 0; i < size; i++) {
                if (this.get(i) != objList.get(i)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return toList().toString();
    }
}
