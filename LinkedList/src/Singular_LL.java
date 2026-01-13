class Node{
    int value;
    Node next;
}
class SingleLinkedList{
    Node head;
    Node tail;
    int size;
    public Node CreateSingleLL(int nodeval){
       // head = new Node();
        Node node = new Node();
        node.next = null;
        node.value=nodeval;
        head = node;
        tail=node;
        return head;
    }

}
public class Singular_LL {
    public static void main(String[] args) {
        SingleLinkedList sc = new SingleLinkedList();
        Node random = sc.CreateSingleLL(55);
        System.out.println(random.value);

    }
}
