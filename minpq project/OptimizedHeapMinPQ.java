package minpq;

import java.util.*;

/**
 * Optimized binary heap implementation of the {@link MinPQ} interface.
 *
 * @param <E> the type of elements in this priority queue.
 * @see MinPQ
 */
public class OptimizedHeapMinPQ<E> implements MinPQ<E> {
    /**
     * {@link List} of {@link PriorityNode} objects representing the heap of element-priority pairs.
     */
    private final List<PriorityNode<E>> elements;
    /**
     * {@link Map} of each element to its associated index in the {@code elements} heap.
     */
    private final Map<E, Integer> elementsToIndex;

    /**
     * Constructs an empty instance.
     */
    public OptimizedHeapMinPQ() {
        elements = new ArrayList<>();
        elementsToIndex = new HashMap<>();
        elements.add(null);
    }

    /**
     * Constructs an instance containing all the given elements and their priority values.
     *
     * @param elementsAndPriorities each element and its corresponding priority.
     */
    public OptimizedHeapMinPQ(Map<E, Double> elementsAndPriorities) {
        elements = new ArrayList<>();
        elementsToIndex = new HashMap<>();
        elements.add(null);
        //elementsToIndex.put(null, 0);
        for (E element : elementsAndPriorities.keySet()) {
            if (!elementsToIndex.containsKey(element)) {
                PriorityNode<E> node = new PriorityNode<E>(element, elementsAndPriorities.get(element));
                elements.add(node);
                elementsToIndex.put(node.getElement(), elements.size()-1);
            }
        }
    }

    @Override
    public void add(E element, double priority) {
        if (contains(element)) {
            throw new IllegalArgumentException("Already contains " + element);
        }

        if (!elementsToIndex.containsKey(element)){
            PriorityNode<E> node = new PriorityNode<E>(element, priority);
            elements.add(node);
            elementsToIndex.put(node.getElement(), elements.size()-1);
            }
    }

    @Override
    public boolean contains(E element) {
        return elementsToIndex.containsKey(element);
    }

    @Override
    public double getPriority(E element) {
        if (!contains(element)) {
            throw new NoSuchElementException("PQ does not contain element");
        }
        return elements.get(elementsToIndex.get(element)).getPriority();
    }

    @Override
    public E peekMin() {
        if (isEmpty()) {
            throw new NoSuchElementException("PQ is empty");
        }
        int minIndex = 1;
        for (int i = 2; i < elements.size(); i++) {
            if (elements.get(i).getPriority() < elements.get(minIndex).getPriority()) {
                minIndex = i;
            }
        }
        return elements.get(minIndex).getElement();
    }

    @Override
    public E removeMin() {
        if (isEmpty()) {
            throw new NoSuchElementException("PQ is empty");
        }

        int minIndex = 1;
        for (int i = 2; i < elements.size(); i++) {
            if (elements.get(i).getPriority() < elements.get(minIndex).getPriority()) {
                minIndex = i;
            }
        }
        return elements.remove(minIndex).getElement();
    }

    @Override
    public void changePriority(E element, double priority) {
        if (!contains(element)) {
            throw new NoSuchElementException("PQ does not contain " + element);
        }
        int index = elementsToIndex.get(element);
        elements.get(index).setPriority(priority);
    }

    @Override
    public int size() {
        return elements.size()-1;
    }
}
