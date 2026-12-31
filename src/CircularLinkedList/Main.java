package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<String> clist= new CircularLinkedList<String>();
        clist.addFirst("Mohammed");
        clist.addFirst("Saleh");
        clist.addLast("Yahya");
        clist.addLast("Hatem");
        clist.removeFirst();
        System.out.println(clist.getFirst());
        System.out.println(clist.getLast());
        clist.diplay();
        clist.rotate();
        clist.diplay();



    }
}