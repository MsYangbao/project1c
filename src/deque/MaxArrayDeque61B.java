package deque;

import java.util.Comparator;

public class MaxArrayDeque61B<T> extends ArrayDeque61B<T> {
    private Comparator<T> comparator;
    public MaxArrayDeque61B(Comparator<T> c) {
        super();
        this.comparator = c;
    }
    public T max() {
        if (this.isEmpty()) {
            return null;
        }
        T maxItem = this.get(0);
        for (int i = 1;i < this.size(); i++) {
            T nowItem = this.get(i);
            if (comparator.compare(nowItem, maxItem) > 0) {
                maxItem = nowItem;
            }
        }
        return  maxItem;
    }
    public T max(Comparator<T> c) {
        if (this.isEmpty()) {
            return null;
        }
        T maxItem = this.get(0);
        for (int i = 1;i < this.size(); i++) {
            T nowItem = this.get(i);
            if (c.compare(nowItem, maxItem) > 0) {
                maxItem = nowItem;
            }
        }
        return  maxItem;
    }
}
