package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<Integer> nlist=new SinglyLinkedList<Integer>();
        nlist.addFirst(2);
        nlist.addFirst(3);
        nlist.addFirst(4);
        nlist.addFirst(5);
        nlist.addLast(6);
        nlist.addLast(7);
        nlist.removeFirst();
        System.out.println(nlist.getFirst());
        System.out.println(nlist.getLast());
        nlist.display();



    }
}