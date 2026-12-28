class Node{
    // data of the node
    int data;
    // next pointer
    Node next;
    // constructor of the node
    Node(int data)
    {
        this.data=data;
        this.next=null;
    }
}
// this class will contain the methods and variables to create and manage the linkedlist
class linkedList{
    // two pointers for head and tail
    Node head=null;
    Node tail=null;
    int size;
    void insertAtEnd(int val)
    {
        Node temp=new Node(val);
        if(head==null)
        {
            head=tail=temp;
        }else{
            tail.next=temp;
            tail=temp;
        }
        size++;
    }
    void addfirst(int val)
    {
        Node temp=new Node(val);
        if(head==null)
        {
            head=tail=temp;
        }else{
            temp.next=head;
            head=temp;
        }
        size++;
    }
    void addAtInd(int val,int idx)
    {
        Node nn=new Node(val);
        if(head==null)
        {
            addfirst(val);
        }
        int i=0;
        Node temp=head;
        while(i<idx-1)
        {
            temp=temp.next;
            i++;
        }
        nn.next=temp.next;
        temp.next=nn;
        size++;
    }
    int removeFirst()
    {
        if(head==null)
        {
            System.out.println("LL is empty!");
            return -1;
        }
        int r= head.data;
        head=head.next;
        if(size==1) tail=null;
        return r;
    }
    int removeLast()
    {
        if(tail==null)
        {
            System.out.println("LL is empty!");
            return -1;
        }
        if(size==1)
        {
            int r=head.data;
            head=tail=null;
            return r;
        }
        // we move one temp node to the prev of the tail node 
        Node prev=head;
        // condition prev next i.e tail next is null
        while(prev.next.next!=null)
        {
            prev=prev.next;
        }
        int data=prev.next.data;
        prev.next=null;
        tail=prev;
        size--;
        return data;
    }
    void printLL()
    {
        if(head==null) 
        {
            System.out.println("LL is empty!!");
        }
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println();
    }
}
public class LLpr{
    public static void main(String[] args) {
        linkedList ll=new linkedList();
        ll.insertAtEnd(10);
        ll.insertAtEnd(20);
        ll.insertAtEnd(30);
        ll.addfirst(44);
        ll.addAtInd(65, 1);
        ll.addAtInd(55, 3);
        ll.printLL();
        ll.removeFirst();
        ll.printLL();
        ll.removeLast();
        ll.printLL();
}