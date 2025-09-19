public class MyCircularLinkedList <T> {
    private MyListNode<T> head;
    private int size = 0;

    public MyCircularLinkedList() {
        head = null;
    }

    public void addToFront(T data) {
        //if the list is null(edge case)
        if(head == null) {
            head = new MyListNode<T>(data);
            head.setPrevious(head);
            head.setNext(head);
            size++;
            return;
        }
        else { 
            //if the lit is not null
            //step 1 - Create the node to add
            MyListNode<T> nodeToAdd = new MyListNode<T>(data);
            //step 2 - Splice in the nodeToAdd's pointers
            nodeToAdd.setNext(head);
            nodeToAdd.setPrevious(head.getPrevious());
            //step 3 - correct correct the last nodes next to point to nodeToAdd
            head.getPrevious().setNext(nodeToAdd);
            //step 4 - correct the current head's previous to point to nodeToAdd
            head.setPrevious(nodeToAdd);
            //step 5 - move the head to nodeToAdd
            head = nodeToAdd;
        }
        //adds size
        size++;
    }

    public void addToEnd(T data) {
        if(head == null) {
            head = new MyListNode<T>(data);
            head.setPrevious(head);
            head.setNext(head);
            size++;
            return;
        }
        else {
            //step 1
            MyListNode<T> addToEnd = new MyListNode<T>(data);
            //step 2
            addToEnd.setNext(head);
            addToEnd.setPrevious(head.getPrevious());
            //step 3
            head.getPrevious().setNext(addToEnd);
            //step 4
            head.setPrevious(addToEnd);
        }
        size++;
    }

    public T removeFromFront() {
        if (head == null) {
            throw new NullPointerException("CircularLinkedList is empty");
        }
        T data = head.getData();

        if(head.getNext() == head) {
            head = null;
        }
        else {
            //last node points to the next head
            head.getPrevious().setNext(head.getNext());
            //next node points back to the previous head
            head.getNext().setPrevious(head.getPrevious());
            //move head forward
            head = head.getNext();
        }
        size--;
        return data;
    }
    
    public T removeFromEnd() {
        if (head == null) {
            throw new NullPointerException("CircularLinkedList is empty");
        }
        MyListNode<T> last = head.getPrevious();
        T data = last.getData();

        if(last == head) {
            head = null;
        }
        else {
            //link the node before last to head
            last.getPrevious().setNext(head);
            
            head.setPrevious(last.getPrevious());
        }
        size--;
        return data;
    }

    public boolean contains(T data) {
        if(head == null) {
            return false;
        }

        MyListNode<T> current = head;

        if(current.getData().equals(data)) {
                return true;
        }
        //checks the start node first
        current = current.getNext();

        //goes through the rest of the list
        while(current != head) {
            if(current.getData().equals(data)) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    public int size() {
        return size;
    }

    public T[] toArray() {
        if(head == null) {
            return (T[]) new Object[0];
        }
        T[] array = (T[]) new Object[size];
        MyListNode<T> current = head;
        for(int i=0; i < size; i++) {
            array[i] = current.getData();
            current = current.getNext();
        }
        return array;
    }

    @Override
    public String toString() {
        String output = "";
        MyListNode<T>  current = head;

        //edge case
        if(head == null) {
            return "null";
        }
        output += (current.getData());
        current = current.getNext();
        while(current != head) {
            output += " <-> " + current.getData();
            current = current.getNext();
        }
        return output + " <-> ";
    }
}