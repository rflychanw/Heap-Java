/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package heap;

/**
 *
 * @author rafly
 */
public class HeapMain {
	    public static void main(String[] args) {
	        Heap heap = new Heap();
	
	        heap.insert(95);
	        heap.insert(75);
	        heap.insert(80);
	        heap.insert(55);
	        heap.insert(60);
	        heap.insert(50);
	        heap.insert(65);
	
	        System.out.println(heap.getHeap());
	
	        heap.remove();
	
	        System.out.println(heap.getHeap());
	
	        heap.remove();
	
	        System.out.println(heap.getHeap());
	    }
}