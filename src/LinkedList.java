public class LinkedList {
    Node head;
    Node tail;
    int size;

    public void addToEnd(int value){
        Node added =new Node(value);
        added.next =null;
        tail.next =added;
        tail = added;
        size++;
        if(size == 1){
            head = added;
        }
    }


    private class Node{
        int value;
        Node next;
        public Node(int value){

            this.value=value;
        }
    }
}
