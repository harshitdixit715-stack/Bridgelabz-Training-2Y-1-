package Queue;

public class QueueImp {
    int arr[] = new int[5];
    int front = 0;
    int rear = 0;
    int size = 0;
    public void enQueue(int data) {
        if (size == arr.length) {
            System.out.println("Queue is Full");
            return;
        }
        arr[rear] = data;
        rear++;
        size++;
    }
    public void deQueue() {
        if (size == 0) {
            System.out.println("Queue is Empty");
            return;
        }
        front++;
        size--;
    }
    public void show() {
        for (int i = front; i < rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        QueueImp q = new QueueImp();
        q.enQueue(10);
        q.enQueue(20);
        q.enQueue(30);
        q.enQueue(40);
        q.enQueue(50);
        q.show();
        q.deQueue();
        q.show();
    }
}