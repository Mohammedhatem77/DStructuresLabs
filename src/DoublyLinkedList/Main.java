package DoublyLinkedList;

public class Main {

    public static void main(String[] args) {

        DoublyLinkedList<Integer> dlist = new DoublyLinkedList<Integer>();

        dlist.addFirst(2);
        dlist.addFirst(3);
        dlist.addFirst(4);
        dlist.addFirst(5);

        dlist.addLast(6);
        dlist.addLast(7);

        System.out.println(dlist.getFirst());
        System.out.println(dlist.getLast());
        System.out.println(dlist.size());

        dlist.removeFirst();
        dlist.removeLast();

        System.out.println(dlist.getFirst());
        System.out.println(dlist.getLast());
        System.out.println(dlist.size());

        System.out.println(dlist.isEmpty());
    }
}