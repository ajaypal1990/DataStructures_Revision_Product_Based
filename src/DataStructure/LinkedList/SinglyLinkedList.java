package DataStructure.LinkedList;

import java.util.Objects;

import static java.util.Objects.checkIndex;

public class SinglyLinkedList<T> {

    private Node<T> head;
    private int size=0;

    private static class Node<T>{
        T data;
        Node<T> next;

        Node(T data){
            this.data=data;
            this.next=null;
        }
    }

    public int findLength(){
        int length=0;
        Node<T> current = head;
        while (current!=null){
            length++;
            current=current.next;
        }
        return length;
    }

    public void add(T data){
        Node<T> newNode =new Node<>(data);
        if (head==null){
            head=newNode;
            return;
        }

        Node<T> current = head;
        while (current.next!=null){
            current=current.next;

        }
        current.next=newNode;
        size++;
    }

    public void addFirst(T data){
        Node<T> newNode=new Node<>(data);
        newNode.next=head;
        head=newNode;
        size++;
    }

    public void addAt(int index,T data){
        if (index<0||index>size){
            throw new IndexOutOfBoundsException("Invalid index");
        }

        Node<T> newNode=new Node<>(data);
        if (index==0){
            addFirst(data);
            return;
        }
        Node<T> current = head;
        for (int i=0;i<index-1;i++){
            current=current.next;
        }
        newNode.next=current.next;
        current.next=newNode;
        size++;
    }

    public void display(){
        Node<T> current = head;
        while (current!=null){
            System.out.print(current.data+" -> ");
            current=current.next;
        }
        System.out.println("null");
    }

    public T get(int index){
        checkIndex1(index);
        Node<T> current = head;
        for (int i =0;i<index;i++){
            current=current.next;
        }
        return current.data;
    }

    public boolean contains(T data){
        Node<T> current = head;
        while (current!=null){
            if (Objects.equals(data, current.data)){
                return true;
            }
            current=current.next;
        }
        return false;
    }

    public T deleteFirst(){
        if (head==null){
            throw new IndexOutOfBoundsException("List is empty");
        }
        T data = head.data;
        head=head.next;
        size--;
        return data;
    }

    public void reverse(){
        Node<T> previous = null;
        Node<T> current = head;

        while (current!=null){
            Node<T> next = current.next;
            current.next=previous;
            previous=current;
            current=next;
        }
        head=previous;
    }

    public T deleteAt(int index){
        checkIndex1(index);

        if (index==0){
            deleteFirst();
        }
        Node<T> current = head;

        for (int i =0;i<index-1;i++){
            current=current.next;
        }
        T data = current.next.data;
        current.next=current.next.next;
        size--;
        return data;
    }

    public T deleteLast(){
        if (head==null){
            throw new IndexOutOfBoundsException("List is Empty");
        }

        // Only one node
        if (head.next==null){
            T data = head.data;
            head=null;
            size--;
            return data;
        }
        // find second last node
        Node<T> current = head;
        while (current.next.next!=null){
            current=current.next;
        }

        T data = current.next.data;
        current.next=null;
        size--;
        return data;
    }
    private void checkIndex1(int index) {
        if (index<0||index>size){
            throw new IndexOutOfBoundsException("Invalid Index");
        }
    }

    public static void main(String[] args) {
        SinglyLinkedList<Integer> singlyLinkedList = new SinglyLinkedList<>();
        singlyLinkedList.add(10);
        singlyLinkedList.add(20);
        singlyLinkedList.add(30);

        singlyLinkedList.display();

        SinglyLinkedList<String> strLinkedList = new SinglyLinkedList<>();
        strLinkedList.add("Ajay");
        strLinkedList.add("Anshu");
        strLinkedList.add("Rashmi");

        strLinkedList.display();
        System.out.println("Size of Str LinkedList is: " + strLinkedList.size);

        strLinkedList.addAt(1, "deepika");
        strLinkedList.display();
        System.out.print("Value at index 1 is: " + strLinkedList.get(1));
        System.out.println();
        System.out.println("Does str list contains Abhi ? " + strLinkedList.contains("Abhi"));
        strLinkedList.add("Abhi");
        System.out.println("Does str list contains Abhi ? " + strLinkedList.contains("Abhi"));
        strLinkedList.display();
        strLinkedList.reverse();
        strLinkedList.display();

    }
}

