import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        /* MyListNode<Integer> node1 = new MyListNode<Integer>(5);
        MyListNode<Integer> node2 = new MyListNode<Integer>(8);
        node1.setNext(node2);
        System.out.println(node1);
        */

        MyCircularLinkedList<Integer> myList = new MyCircularLinkedList<>();
        myList.addToFront(4);
        myList.addToFront(2);
        myList.addToFront(5);
        myList.addToFront(1);
        myList.addToFront(9);
        myList.addToFront(11);
        myList.addToFront(13);
        myList.addToEnd(999999);
        

        try {
            myList.removeFromFront();
        } 
        catch (NullPointerException e) {
            System.out.println("Tried to remove from an empty list.");
        }

        System.out.println(myList);
        System.out.println("Array: " + Arrays.toString(myList.toArray()));
    }
}
