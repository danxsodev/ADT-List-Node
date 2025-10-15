package org.example;


// ======================================================
// Implementação modular de NodePositionList
// ======================================================

public class NodePositionList<E> {

    private Node<E> header;
    private Node<E> trailer;
    private int size;

    // ---------- Construtor ----------
    public NodePositionList() {
        header = new Node<>(null, null, null, this);
        trailer = new Node<>(null, header, null, this);
        header.next = trailer;
        size = 0;
    }

    // ---------- Métodos de verificação ----------
    private Node<E> validate(Node<E> p) {
        if (p == null || p == header || p == trailer)
            throw new InvalidPositionException("Posição inválida.");
        if (p.owner != this)
            throw new InvalidPositionException("Nó não pertence a esta lista.");
        return p;
    }

    private void checkOwnership(Node<E> pred, Node<E> succ) {
        if (pred.owner != this || succ.owner != this)
            throw new InvalidPositionException("Um dos nós não pertence a esta lista.");
    }

    // ---------- Método auxiliar genérico ----------
    private void addBetween(E e, Node<E> predecessor, Node<E> successor) {
        checkOwnership(predecessor, successor);
        Node<E> newest = new Node<>(e, predecessor, successor, this);
        predecessor.next = newest;
        successor.prev = newest;
        size++;
    }

    // ---------- Inserções ----------
    public void addFirst(E e) {
        addBetween(e, header, header.next);
    }

    public void addLast(E e) {
        addBetween(e, trailer.prev, trailer);
    }

    public void addBefore(Node<E> p, E e) {
        Node<E> node = validate(p);
        addBetween(e, node.prev, node);
    }

    // ---------- Operações principais ----------
    public void makeFirst(Node<E> p) {
        Node<E> node = validate(p);
        if (node == header.next) return;

        // desconecta o nó da posição atual
        node.prev.next = node.next;
        node.next.prev = node.prev;

        // insere logo após o header
        node.next = header.next;
        node.prev = header;
        header.next.prev = node;
        header.next = node;
    }

    public void reverse() {
        Node<E> current = header;
        Node<E> temp = null;

        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev; // avança
        }

        if (temp != null) {
            Node<E> oldHeader = header;
            header = trailer;
            trailer = oldHeader;
        }
    }

    // ---------- Métodos de acesso ----------
    public int size() { return size; }

    public boolean isEmpty() { return size == 0; }

    public Node<E> firstNode() { return isEmpty() ? null : header.next; }

    public Node<E> lastNode() { return isEmpty() ? null : trailer.prev; }

    // ---------- Impressão da lista ----------
    public void printList() {
        Node<E> current = header.next;
        System.out.print("[ ");
        while (current != trailer) {
            System.out.print(current.element + " ");
            current = current.next;
        }
        System.out.println("]");
    }
}

