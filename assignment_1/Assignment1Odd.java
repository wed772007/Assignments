package assignment_1;

import java.util.*;

public class Assignment1Odd {

    // Q1: Clone an array
    public static int[] cloneArray(int[] arr) {
        return Arrays.copyOf(arr, arr.length);
    }

    // Q3: Remove a specific element from an array (first occurrence)
    public static int[] removeElement(int[] arr, int target) {
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i;
                break;
            }
        }
        if (index == -1) return Arrays.copyOf(arr, arr.length);

        int[] result = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != index) {
                result[j++] = arr[i];
            }
        }
        return result;
    }

    static class SNode {
        int data;
        SNode next;
        SNode(int data) { this.data = data; }
    }

    // Q5: Concatenate two singly linked lists
    public static SNode concatenate(SNode head1, SNode head2) {
        if (head1 == null) return head2;
        SNode curr = head1;
        while (curr.next != null) curr = curr.next;
        curr.next = head2;
        return head1;
    }

    // Q7: Search for element in singly linked list and return its position (1-based; -1 if not found)
    public static int searchPositionSingly(SNode head, int target) {
        int pos = 1;
        SNode curr = head;
        while (curr != null) {
            if (curr.data == target) return pos;
            curr = curr.next;
            pos++;
        }
        return -1;
    }

    // Q9: Remove at specific position (0-based) from singly linked list
    public static SNode removeAtPositionSingly(SNode head, int pos) {
        if (head == null || pos < 0) return head;
        if (pos == 0) return head.next;

        SNode curr = head;
        for (int i = 0; i < pos - 1 && curr.next != null; i++) {
            curr = curr.next;
        }
        if (curr.next != null) {
            curr.next = curr.next.next;
        }
        return head;
    }

    static class DNode {
        int data;
        DNode prev, next;
        DNode(int data) { this.data = data; }
    }

    // Q11: Traverse doubly linked list in reverse and print all elements
    public static void printReverseDoubly(DNode tail) {
        DNode curr = tail;
        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.prev;
        }
        System.out.println();
    }

    static class CNode {
        int data;
        CNode next;
        CNode(int data) { this.data = data; }
    }

    // Q13: Insert a node at a specific position (0-based) in a circular linked list
    public static CNode insertAtPositionCircular(CNode head, int data, int pos) {
        CNode newNode = new CNode(data);
        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }
        if (pos <= 0) {
            CNode tail = head;
            while (tail.next != head) tail = tail.next;
            newNode.next = head;
            tail.next = newNode;
            return newNode;
        }
        CNode curr = head;
        for (int i = 0; i < pos - 1 && curr.next != head; i++) {
            curr = curr.next;
        }
        newNode.next = curr.next;
        curr.next = newNode;
        return head;
    }

    // Q15: Search for an element in a circular linked list (returns index or -1)
    public static int searchCircular(CNode head, int target) {
        if (head == null) return -1;
        CNode curr = head;
        int idx = 0;
        do {
            if (curr.data == target) return idx;
            curr = curr.next;
            idx++;
        } while (curr != head);
        return -1;
    }
}
