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

    public int get(int position){
        int current = 0;
        Node currentNode = head;
        while(current != position){
            currentNode = currentNode.next;
            current++;
        }
        return currentNode.value;
    }




    private class Node{
        int value;
        Node next;
        public Node(int value){

            this.value=value;
        }
    }
}
