package Queue;
import java.util.*;

public class StackWithQueue {
    Queue<Integer> q1 = new LinkedList<>();
    Queue<Integer> q2 = new LinkedList<>();
    public void push(int data) {
        q2.offer(data);
        while (!q1.isEmpty()) {
            q2.offer(q1.poll());
        }
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }
    public int peek() {
        if (q1.isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        return q1.peek();
    }
    public int pop() {
        if (q1.isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        return q1.poll();
    }
    public boolean isEmpty() {
        return q1.isEmpty();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StackWithQueue s = new StackWithQueue();
        System.out.println("Enter 3 elements:");
        for (int i = 0; i < 3; i++) {
            int data = sc.nextInt();
            s.push(data);
        }
        System.out.println("Top element: " + s.peek());
        System.out.println("Pop: " + s.pop());
        System.out.println("Pop: " + s.pop());
        System.out.println("Top element: " + s.peek());
        System.out.println("Is Stack Empty: " + s.isEmpty());
        sc.close();
    }
}
