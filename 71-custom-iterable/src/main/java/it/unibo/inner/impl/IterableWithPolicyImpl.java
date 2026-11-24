package it.unibo.inner.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import it.unibo.inner.api.IterableWithPolicy;
import it.unibo.inner.api.Predicate;

/**
 * IterableWithPolicyImpl
 */
public class IterableWithPolicyImpl<T> implements IterableWithPolicy<T> {

    private final List<T> list = new ArrayList<>();
    private Predicate<T> predicate;

    public IterableWithPolicyImpl(final T[] args) {
        this(args, new Predicate<T>() {
            @Override
            public boolean test(T elem) {
                return true;
            }
        });
    }

    public IterableWithPolicyImpl(final T[] args, final Predicate<T> predicate) {
        this.list.addAll(Arrays.asList(args));
        this.predicate = predicate;
    }

    private class IteratorImpl implements Iterator<T> {

        private int current;

        private boolean hasOtherValidElements() {
            for (int i = current; i < IterableWithPolicyImpl.this.list.size(); i++) {
                if (IterableWithPolicyImpl.this.predicate.test(IterableWithPolicyImpl.this.list.get(i))) {
                    return true;
                }
            }
            return false;
        }

        @Override
        public boolean hasNext() {
            return this.hasOtherValidElements() && current < IterableWithPolicyImpl.this.list.size();
        }

        @Override
        public T next() {
            while (hasNext()) {
                if (IterableWithPolicyImpl.this.predicate.test(IterableWithPolicyImpl.this.list.get(current))) {
                    return IterableWithPolicyImpl.this.list.get(current++);
                }
                this.current++;
            }
            throw new NoSuchElementException("Iteratore già alla fine della lista!");
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new IteratorImpl();
    }

    @Override
    public void setIterationPolicy(Predicate<T> filter) {
        this.predicate = filter;
    }

    @Override
    public String toString() {
        final List<T> validElements = new ArrayList<>();
        for (final T elem : this) {
            validElements.add(elem);
        }
        return validElements.toString();
    }
}
