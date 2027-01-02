package assignment_1;

public class CircularLinkedListLab {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    Node last;

    // Question 13: Insert a node at a specific position (0-based) in a circular linked list
    public void insertAtPosition(int data, int pos) {
        Node newNode = new Node(data);
        if (last == null) {
            last = newNode;
            last.next = last;
            return;
        }
        if (pos <= 0) {
            newNode.next = last.next;
            last.next = newNode;
            return;
        }
        Node curr = last.next;
        for (int i = 0; i < pos - 1 && curr != last; i++) {
            curr = curr.next;
        }
        newNode.next = curr.next;
        curr.next = newNode;
        if (curr == last) last = newNode;
    }

    // Question 15: Search for an element in a circular linked list
    public boolean search(int key) {
        if (last == null) return false;
        Node curr = last.next;
        do {
            if (curr.data == key) return true;
            curr = curr.next;
        } while (curr != last.next);
        return false;
    }

    public void printList() {
        if (last == null) {
            System.out.println("Empty");
            return;
        }
        Node curr = last.next;
        do {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        } while (curr != last.next);
        System.out.println("(back to head)");
    }

    public static void main(String[] args) {
        CircularLinkedListLab cll = new CircularLinkedListLab();
        cll.insertAtPosition(10, 0);
        cll.insertAtPosition(20, 1);
        cll.insertAtPosition(15, 1);
        System.out.print("Q13 After insert: ");
        cll.printList();
        System.out.println("Q15 Search 15: " + cll.search(15));
    }
}
