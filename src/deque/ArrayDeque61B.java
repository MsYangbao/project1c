package deque;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.lang.Math;

public class ArrayDeque61B<T> implements Deque61B<T> {
    private T[] items;
    private int size;

    public ArrayDeque61B() {
        items = (T[]) new Object[8];
        size = 0;
    }

    @Override
    public void addFirst(T x) {
        size = size + 1;
        if (size > items.length) {
            T[] newItems = (T[]) new Object[2*(size - 1)];
            System.arraycopy(items, 0, newItems,0, size - 1);
            items = newItems;
        }
        System.arraycopy(items, 0, items, 1, size - 1);
        items[0] = x;
    }

    @Override
    public void addLast(T x) {
        size = size + 1;
        if (size > items.length) {
            T[] newItems = (T[]) new Object[2*(size - 1)];
            System.arraycopy(items, 0, newItems, 0, size - 1);
            items = newItems;
        }
        items[size - 1] = x;
    }

    @Override
    public List<T> toList() {
        if (size == 0) return List.of();
        List<T> returnList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            returnList.add(items[i]);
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
        return size;
    }

    @Override
    public T removeFirst() {
        if (size == 0) return null;
        T removedItem = items[0];
        for (int i=0; i < size - 1; i++) {
            items[i] = items[i + 1];
        }
        return removedItem;
    }

    @Override
    public T removeLast() {
        if (size == 0) return null;
        T removedItem = items[size - 1];
        items[size - 1] = null;
        return removedItem;
    }

    @Override
    public T get(int index) {
        if (index < size && index >= 0) return items[index];
        return null;
    }

    @Override
    public T getRecursive(int index) {
        throw new UnsupportedOperationException("No need to implement getRecursive for proj 1b");
    }

    @Override
    public Iterator<T> iterator() {
        return new ArrayDequeIterator();
    }

    private class ArrayDequeIterator implements Iterator<T> {
        private int wizPos;
        public ArrayDequeIterator() {
            wizPos = 0;
        }
        @Override
        public boolean hasNext() {
            return wizPos < size;
        }

        @Override
        public T next() {
            T returnItem = null;
            if (hasNext()) {
                returnItem = items[wizPos];
                wizPos += 1;
            }
            return returnItem;
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj instanceof ArrayDeque61B<?> objArr) {
            if (objArr.size() != size) return false;
            for (int i=0; i<size; i++) {
                if (objArr.get(i) != items[i]) {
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