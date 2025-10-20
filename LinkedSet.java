import java.util.Iterator;
import java.util.NoSuchElementException;


/**
 * Provides an implementation of the Set interface.
 * A doubly-linked list is used as the underlying data structure.
 * Although not required by the interface, this linked list is
 * maintained in ascending natural order. In those methods that
 * take a LinkedSet as a parameter, this order is used to increase
 * efficiency.
 *
 * @author Dean Hendrix (dh@auburn.edu)
 * @author Muntassir Omer (mmo0030@auburn.edu)
 *
 */
public class LinkedSet<T extends Comparable<T>> implements Set<T> {

    //////////////////////////////////////////////////////////
    // Do not change the following three fields in any way. //
    //////////////////////////////////////////////////////////

    /** References to the first and last node of the list. */
    Node front;
    Node rear;

    /** The number of nodes in the list. */
    int size;

    /////////////////////////////////////////////////////////
    // Do not change the following constructor in any way. //
    /////////////////////////////////////////////////////////

    /**
     * Instantiates an empty LinkedSet.
     */
    public LinkedSet() 
    {
        front = null;
        rear = null;
        size = 0;
    }


    //////////////////////////////////////////////////
    // Public interface and class-specific methods. //
    //////////////////////////////////////////////////

    ///////////////////////////////////////
    // DO NOT CHANGE THE TOSTRING METHOD //
    ///////////////////////////////////////
    /**
     * Return a string representation of this LinkedSet.
     *
     * @return a string representation of this LinkedSet
     */
    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder result = new StringBuilder();
        result.append("[");
        for (T element : this) {
            result.append(element + ", ");
        }
        result.delete(result.length() - 2, result.length());
        result.append("]");
        return result.toString();
    }


    ///////////////////////////////////
    // DO NOT CHANGE THE SIZE METHOD //
    ///////////////////////////////////
    /**
     * Returns the current size of this collection.
     *
     * @return  the number of elements in this collection.
     */
    public int size() {
        return size;
    }

    //////////////////////////////////////
    // DO NOT CHANGE THE ISEMPTY METHOD //
    //////////////////////////////////////
    /**
     * Tests to see if this collection is empty.
     *
     * @return  true if this collection contains no elements, false otherwise.
     */
    public boolean isEmpty() {
        return (size == 0);
    }


    /**
     * Ensures the collection contains the specified element. Neither duplicate
     * nor null values are allowed. This method ensures that the elements in the
     * linked list are maintained in ascending natural order.
     *
     * @param  element  The element whose presence is to be ensured.
     * @return true if collection is changed, false otherwise.
     */
    public boolean add(T element) 
    {
        if (element == null || this.contains(element)) 
        {
            return false;
        }
        Node a = new Node(element);
        if (isEmpty()) 
        {
            front = a;
            rear = a;
            size++;
            return true;
        }
        Node p = front;
        if (p.element.compareTo(element) > 0) 
            {
                p.prev = a;
                a.next = p;
                front = a;
                size++;
                return true;
            }
        for (int i = 0; i < size; i++) 
        {
            if (p.element.compareTo(element) > 0 && !(p.equals(rear))) 
            {
                a.prev = p.prev;
                p.prev.next = a;
                p.prev = a;
                a.next = p;
                size++;
                return true;
            }
            p = p.next;
        }
        a.prev = rear;
        rear.next = a;
        rear = a;
        size++;
        return true;
    }

    /**
     * Ensures the collection does not contain the specified element.
     * If the specified element is present, this method removes it
     * from the collection. This method, consistent with add, ensures
     * that the elements in the linked lists are maintained in ascending
     * natural order.
     *
     * @param   element  The element to be removed.
     * @return  true if collection is changed, false otherwise.
     */
    public boolean remove(T element) 
    {
        Node p = front;
        if (p.element.equals(element) && size == 1) 
        {
            front = null;
            rear = null;
            size--;
            return true;
        }
        if (p.element.equals(element)) 
        {
            front = p.next;
            p.next.prev = front;
            p.next = null;
            p.prev = null;
            size--;
            return true;
        }
        if (rear.element.equals(element)) 
        {
            p.prev.next = rear;
            rear = p.prev;
            p.next = null;
            p.prev = null;
            size--;
            return true;
        }
        for (int i = 0; i < size; i++) 
        {
            if (p.element.equals(element)) 
            {
                p.prev.next = p.next;
                p.next.prev = p.prev;
                p.next = null;
                p.prev = null;
                size--;
                return true;
            }
            p = p.next;
        }
        return false;
    }

    


    /**
     * Searches for specified element in this collection.
     *
     * @param   element  The element whose presence in this collection is to be tested.
     * @return  true if this collection contains the specified element, false otherwise.
     */
    public boolean contains(T element) 
    {
        Node p = front;
        for (int i = 0; i < size; i++) 
        {
            if (p.element.equals(element)) 
            {
                return true;
            }
            p = p.next;
        }
        if (p != null && p.element.equals(element)) 
            {
                return true;
            }
        return false;
    }


    /**
     * Tests for equality between this set and the parameter set.
     * Returns true if this set contains exactly the same elements
     * as the parameter set, regardless of order.
     *
     * @return  true if this set contains exactly the same elements as
     *               the parameter set, false otherwise
     */
    public boolean equals(Set<T> s) 
    {
        return equals((LinkedSet<T>)s);
    }


    /**
     * Tests for equality between this set and the parameter set.
     * Returns true if this set contains exactly the same elements
     * as the parameter set, regardless of order.
     *
     * @return  true if this set contains exactly the same elements as
     *               the parameter set, false otherwise
     */
    public boolean equals(LinkedSet<T> s) 
    {
        if (s.size() != this.size()) 
        {
            return false;
        }
        Node p = this.front;
        Node otherPointer = s.front;
        for (int i = 0; i < this.size; i++)
        {
            boolean output = false;
            for (int j = 0; j < s.size; j++)
            {
                if (p.element.equals(otherPointer.element)) 
                {
                    output = true;
                }
                otherPointer = otherPointer.next;
            }
            if (!output) 
            {
                return false;
            }
            otherPointer = s.front;
            p = p.next;
        }
        return true;
    }


    /**
     * Returns a set that is the union of this set and the parameter set.
     *
     * @return  a set that contains all the elements of this set and the parameter set
     */
    public Set<T> union(Set<T> s)
    {
        return union((LinkedSet<T>)s);
    }


    /**
     * Returns a set that is the union of this set and the parameter set.
     *
     * @return  a set that contains all the elements of this set and the parameter set
     */
    public Set<T> union(LinkedSet<T> s)
    {
        if (equals(s)) 
        {
            return this;
        }
        Node p = this.front;
        Node otherPointer = s.front;
        Set<T> result = new LinkedSet<T>();
        for (int i = 0; i < size; i++) 
        {
            result.add(p.element);
            p = p.next;
        }
        for (int i = 0; i < s.size; i++) 
        {
            result.add(otherPointer.element);
            otherPointer = otherPointer.next;
        }
        return result;
    }


    /**
     * Returns a set that is the intersection of this set and the parameter set.
     *
     * @return  a set that contains elements that are in both this set and the parameter set
     */
    public Set<T> intersection(Set<T> s) 
    {
        return intersection((LinkedSet<T>)s);
    }

    /**
     * Returns a set that is the intersection of this set and
     * the parameter set.
     *
     * @return  a set that contains elements that are in both
     *            this set and the parameter set
     */
    public Set<T> intersection(LinkedSet<T> s) 
    {
        Node p = this.front;
        Node otherPointer = s.front;
            Set<T> result = new LinkedSet<T>();
        for (int i = 0; i < this.size; i++)
        {
            for (int j = 0; j < s.size; j++)
            {
                if (p.element.equals(otherPointer.element)) 
                {
                    result.add(p.element);
                }
                otherPointer = otherPointer.next;
            }
            otherPointer = s.front;
            p = p.next;
        }
        return result;
    }


    /**
     * Returns a set that is the complement of this set and the parameter set.
     *
     * @return  a set that contains elements that are in this set but not the parameter set
     */
    public Set<T> complement(Set<T> s) 
    {
        return complement((LinkedSet<T>)s);
    }


    /**
     * Returns a set that is the complement of this set and
     * the parameter set.
     *
     * @return  a set that contains elements that are in this
     *            set but not the parameter set
     */
    public Set<T> complement(LinkedSet<T> s) 
    {
        if (equals(s)) 
        {
            return new LinkedSet<T>();
        }
        if (this.isEmpty()) 
        {
            return s;
        }
        if (s.isEmpty()) 
        {
            return this;
        }
        Set<T> union = (LinkedSet<T>)this.union(s);
        Set<T> intersection = (LinkedSet<T>)this.intersection(s);
        Iterator<T> iterator = intersection.iterator();
        T p = iterator.next();
        for (int i = 0; i < intersection.size() - 1; i++) 
        {
            union.remove(p);
            p = iterator.next();
        }
        union.remove(p);
        return union;
    }


    /**
     * Returns an iterator over the elements in this LinkedSet.
     * Elements are returned in ascending natural order.
     *
     * @return  an iterator over the elements in this LinkedSet
     */
    public Iterator<T> iterator() 
    {
        return new LinkedSetIterator();
    }

    private class LinkedSetIterator implements Iterator<T> 
    {
        private Node current;

        public LinkedSetIterator() 
        {
            current = front;
        }

        @Override
        public boolean hasNext() 
        {
            return current != null;
        }

        @Override
        public T next() 
        {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T element = current.element;
            current = current.next;
            return element;
        }

        @Override
        public void remove() 
        {
            throw new UnsupportedOperationException("remove() is not supported");
        }
    }


    /**
     * Returns an iterator over the elements in this LinkedSet.
     * Elements are returned in descending natural order.
     *
     * @return  an iterator over the elements in this LinkedSet
     */
    public Iterator<T> descendingIterator() 
    {
        return new DescendingIterator(this);
    }

    private class DescendingIterator implements Iterator<T> 
    {
        private Node current;

        public DescendingIterator(LinkedSet<T> s) 
        {
            current = s.rear;
        }

        @Override
        public boolean hasNext() 
        {
            return current != null;
        }

        @Override
        public T next() 
        {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T element = current.element;
            current = current.prev;
            return element;
        }

        @Override
        public void remove() 
        {
            throw new UnsupportedOperationException("remove() is not supported");
        }
    }


    /**
     * Returns an iterator over the members of the power set
     * of this LinkedSet. No specific order can be assumed.
     *
     * @return  an iterator over members of the power set
     */
    public Iterator<Set<T>> powerSetIterator() {
        return new PowerSetIterator(this);
    }

    public class PowerSetIterator implements Iterator<Set<T>> 
    {
        int n;

        int m;
        
        int current;
        
        Node set = rear;

        public PowerSetIterator(Set<T> s) 
        {
            n = s.size();
            m = (int)(Math.pow(2, n));
            current = 0;
        }

    @Override
    public boolean hasNext() {
        return current < m;
    }

    @Override
    public Set<T> next() 
    {
        if (!hasNext()) 
        {
            throw new NoSuchElementException();
        }  
         
        Set<T> result = new LinkedSet<T>();
         
                    
        char[] bitString = Integer.toBinaryString(current).toCharArray();

        for (int i = bitString.length - 1; i >= 0; i--) 
        {
            if (bitString[i] == 1) {
               result.add(set.element);
               set = set.prev;                        
            }
            else 
            {
               set = set.prev;
            }
        }  
      
         
        current = current + 1;           
        return result;
    }

    @Override
    public void remove() 
    {
        throw new UnsupportedOperationException("Remove operation is not supported.");
    }
    }


    //////////////////////////////
    // Private utility methods. //
    //////////////////////////////

    // Feel free to add as many private methods as you need.

    ////////////////////
    // Nested classes //
    ////////////////////

    //////////////////////////////////////////////
    // DO NOT CHANGE THE NODE CLASS IN ANY WAY. //
    //////////////////////////////////////////////

    /**
     * Defines a node class for a doubly-linked list.
     */
    class Node {
        /** the value stored in this node. */
        T element;
        /** a reference to the node after this node. */
        Node next;
        /** a reference to the node before this node. */
        Node prev;

        /**
         * Instantiate an empty node.
         */
        public Node() {
            element = null;
            next = null;
            prev = null;
        }

        /**
         * Instantiate a node that containts element
         * and with no node before or after it.
         */
        public Node(T e) {
            element = e;
            next = null;
            prev = null;
        }
    }

}


class Main
{
    public static void main(String[] args) 
    {
        LinkedSet l = new LinkedSet<>();
        LinkedSet t = new LinkedSet<>();
        int a = 1;
        /*l.add(2);
        l.add(3);
        t.add(6);
        t.add(5);
        t.add(4);*/
        System.out.println(l.contains(4)); 
        l.add(4); 
        System.out.println(l);
        System.out.println(l.contains(4)); 
        l.add(1); 
        l.add(5); 
        l.add(3); 
        l.add(1); 
        l.add(2); 
        System.out.println(l);
        System.out.println(l.contains(3)); 
        l.remove(4); 
        System.out.println(l);
        System.out.println(l.contains(4)); 
        l.remove(1); 
        l.remove(5);
        System.out.println(l);
        System.out.println(l.contains(5));
    }
}