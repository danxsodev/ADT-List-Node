package org.example;

// ======================================================
// Classe principal
// ======================================================

public class Main {
    public static void main(String[] args) {
        NodePositionList<String> list = new NodePositionList<>();

        System.out.println("== Adicionando elementos ==");
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");
        list.addLast("D");
        list.printList(); // [ A B C D ]

        System.out.println("\n== addFirst('X') ==");
        list.addFirst("X");
        list.printList(); // [ X A B C D ]

        System.out.println("\n== addBefore(C, 'Z') ==");
        Node<String> nodeC = list.firstNode().getNext().getNext().getNext(); // nó com 'C'
        list.addBefore(nodeC, "Z");
        list.printList(); // [ X A B Z C D ]

        System.out.println("\n== makeFirst(C) ==");
        list.makeFirst(nodeC);
        list.printList(); // [ C X A B Z D ]

        System.out.println("\n== reverse() ==");
        list.reverse();
        list.printList(); // [ D Z B A X C ]
    }
}
