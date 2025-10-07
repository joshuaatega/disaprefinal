/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ategaqueuelinked;

/**
 *
 * @author User
 */
public class Node {
    private Student data;
    private Node next;
    
    public Node(Student data) {
        this.data = data;
        this.next = null;
    }
    
    public Student getData() {
        return data;
    }
    public void setNext(Node next) {
        this.next = next;
       
    }
}
