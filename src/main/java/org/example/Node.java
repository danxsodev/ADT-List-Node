package org.example;

/*

 Classe Node - Representa um nó da lista duplamente ligada

*/


public class Node<E> {
    E element;
    Node<E> prev;
    Node<E> next;
    NodePositionList<E> owner; // referência à lista dona

    public Node(E element, Node<E> prev, Node<E> next, NodePositionList<E> owner) {
        this.element = element;
        this.prev = prev;
        this.next = next;
        this.owner = owner;
    }

    public E getElement() { return element; }
    public Node<E> getNext() { return next; }
    public Node<E> getPrev() { return prev; }

    @Override
    public String toString() {
        return String.valueOf(element);
    }
}
