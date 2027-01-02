package assignment_1;

public class DoublyLinkedListLab {

    static class Node {
        int data;
        Node prev, next;
        Node(int data) { this.data = data; }
    }

    Node head, tail;

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    // Question 11: Traverse a doubly linked list in reverse and print all the elements
    public void printReverse() {
        Node curr = tail;
        while (curr != null) {
            System.out.print(curr.data + " <-> ");
            curr = curr.prev;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        DoublyLinkedListLab dll = new DoublyLinkedListLab();
        dll.addLast(10);
        dll.addLast(20);
        dll.addLast(30);
        System.out.print("Q11 Reverse: ");
        dll.printReverse();
    }
}
