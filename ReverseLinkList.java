class Node{
    int data;
    Node next;
    Node(int d){
        this.data  = d;
        Node next;
    }

    Node reverse(Node head){
        Node prev = null;
        Node curr = head;

        while (curr!=null) {
            Node temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }
    void printAll(Node head){
        Node temp = head;
        while (temp!= null) {
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }
}



public class ReverseLinkList {
    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        head =     head.reverse(head);
        head.printAll(head);


    }
}
