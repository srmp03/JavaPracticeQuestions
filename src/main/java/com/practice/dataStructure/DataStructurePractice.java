package com.practice.dataStructure;

public class DataStructurePractice {

    // 1. A Simple Singly Linked List Implementation
    public static class SimpleLinkedList {
        private Node head;

        private static class Node {
            int data;
            Node next;

            Node(int data) {
                this.data = data;
                this.next = null;
            }
        }

        public void add(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
                return;
            }
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }

        public void printList() {
            Node current = head;
            System.out.print("   List state: ");
            while (current != null) {
                System.out.print(current.data + " -> ");
                current = current.next;
            }
            System.out.println("null");
        }
    }

    public static void demonstrateDataStructure() {
        System.out.println("1. Simple Singly Linked List");
        SimpleLinkedList list = new SimpleLinkedList();
        System.out.println("   Adding 10, 20, 30 to the list...");
        list.add(10);
        list.add(20);
        list.add(30);
        list.printList();
    }
}
