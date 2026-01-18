class Node{
    int value;
    Node next;
}
class SinglyLinkedList{
    Node head;
    Node tail;
    int size;
    Node createSingleLinkedList(int nodevalue){
        // head = new Node();
        Node node = new Node();
        node.next=null;
        node.value=nodevalue;
        head = node;
        tail = node;
        size = 1;
        return head;

    }
    void insertLinkedList(int nodeValue , int location){
        Node node = new Node();
        node.value = nodeValue;
        if(head == null){
            createSingleLinkedList(nodeValue);
        }else if(location ==0){
            node.next = head;
            head = node;
        }else if ( location >= size){
            node.next = null;
            tail.next = node;
            tail = node;
        }else{
            Node tempnode = head;
            int index = 0;
            while(index < location -1){
                tempnode = tempnode.next;
                index++;
            }
            Node nextnode = tempnode.next;
            tempnode.next = node;
            node.next= nextnode;
        }
        size++;
    }
}
public class Main {
    public static void main(String[] args) {
        SinglyLinkedList sl = new SinglyLinkedList();
        sl.createSingleLinkedList(55);
        sl.insertLinkedList(100,0);
        sl.insertLinkedList(200,1);
        System.out.println("Printing value of the node that is head " + sl.head.value );
        System.out.println("printing value of second node " + sl.head.next.value);
        System.out.println("Printing last node value! " + sl.tail.value);


    }
}
