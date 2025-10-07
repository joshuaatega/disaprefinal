/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ategaqueuelinked;

/**
 *
 * @author User
 */
public class QueueLinkedList {
    private Node front;
    private Node rear;
    
    public QueueLinkedList() {
        this.front = null;
        this.rear = null;
    }
    
    // Enqueue operation
    public void enqueue(Student student) {
        Node newNode = new Node(Student);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.setNext(newNode);
            rear = newNode;
        }
    }
    // dequeue operation
    public Student dequeue() {
        if (front ==null) {
            return null;
        }
        Student data = front.getData();
        front = front.getNext();
        if (front == null) {
            rear = null;
        }
        return data;
    }
    
    // Peek operation
    public boolean isEmpty() {
        return front
    }
}
