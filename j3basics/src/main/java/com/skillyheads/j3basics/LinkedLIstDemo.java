package com.skillyheads.j3basics;

public class LinkedLIstDemo {
    public static void main(String[] args) {
        class Node{
            int element;
            Node next;

            public Node(int element) {
                this.element = element;
            }
        }

        Node head = new Node(10);

        head.next = new Node(20);

        head.next.next = new Node(30);

        head.next.next.next = new Node(40);

        head.next.next = null;
    }
}
