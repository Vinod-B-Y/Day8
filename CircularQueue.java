package day8;
public class CircularQueue {
static int[] queue = new int[5];
    static int front = 0;
    static int rear = -1;
    static int count = 0;
    static void enqueue(int value) {
      if (count == queue.length) {
            System.out.println("Queue is full");
        } else {
            rear = (rear + 1) % queue.length;
            queue[rear] = value;
            count++;
            System.out.println(value + " added");
        }
    }
static void dequeue() {
if (count == 0) {
            System.out.println("Queue is empty");
        } else {
            System.out.println(queue[front] + " removed");

            front = (front + 1) % queue.length;
            count--;
        }
    }

    static void display() {

        if (count == 0) {
            System.out.println("Queue is empty");
        } else {

            System.out.println("Queue elements:");

            int i = front;

            for (int j = 0; j < count; j++) {
                System.out.print(queue[i] + " ");
                i = (i + 1) % queue.length;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        enqueue(10);
        enqueue(20);
        enqueue(30);
        display();
        dequeue();
        display();
    }
}