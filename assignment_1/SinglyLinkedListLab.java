package assignment_1;

public class SinglyLinkedListLab {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    Node head;

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node curr = head;
        while (curr.next != null) curr = curr.next;
        curr.next = newNode;
    }

    // Question 5: Concatenate two linked lists
    public static Node concatenate(Node list1, Node list2) {
        if (list1 == null) return list2;
        Node curr = list1;
        while (curr.next != null) curr = curr.next;
        curr.next = list2;
        return list1;
    }

    // Question 7: Search for element in singly linked list and return its position
    public int searchPosition(int key) {
        Node curr = head;
        int pos = 1;
        while (curr != null) {
            if (curr.data == key) return pos;
            curr = curr.next;
            pos++;
        }
        return -1;
    }

    // Question 9: Remove at specific position from singly linked list
    public void removeAtPosition(int index) {
        if (head == null || index < 0) return;
        if (index == 0) {
            head = head.next;
            return;
        }
        Node curr = head;
        for (int i = 0; i < index - 1 && curr.next != null; i++) {
            curr = curr.next;
        }
        if (curr.next != null) {
            curr.next = curr.next.next;
        }
    }

    public void printList() {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        SinglyLinkedListLab list1 = new SinglyLinkedListLab();
        list1.addLast(1);
        list1.addLast(2);
        list1.addLast(3);

        SinglyLinkedListLab list2 = new SinglyLinkedListLab();
        list2.addLast(4);
        list2.addLast(5);

        list1.head = concatenate(list1.head, list2.head);
        System.out.print("Q5 Concatenated: ");
        list1.printList();

        System.out.println("Q7 Position of 4: " + list1.searchPosition(4));

        list1.removeAtPosition(2);
        System.out.print("Q9 After removing index 2: ");
        list1.printList();
    }
}
