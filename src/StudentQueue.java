public class StudentQueue {

    class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    Node front;
    Node rear;

    // TODO 1: Check whether the queue is empty.
    public boolean isEmpty() {
        return front == null;
    }

    // TODO 2: Add a student to the rear of the queue.
    // Step 1: Create a new node.
    // Step 2: If the queue is empty, update front and rear.
    // Step 3: Otherwise, connect the current rear to the new node.
    // Step 4: Update rear.
    public void enqueue(Student s) {
        Node newNode = new Node(s);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // TODO 3: Remove and return the student at the front.
    // Step 1: Check whether the queue is empty.
    // Step 2: Store the data of the front node.
    // Step 3: Move front to the next node.
    // Step 4: If front becomes null, update rear to null.
    // Step 5: Return the removed student.
    public Student dequeue() {
        if (isEmpty()) {
            return null;
        }

        Student removed = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return removed;
    }

    public void display() {
        Node current = front;

        System.out.println("\nWaiting Queue:");

        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}