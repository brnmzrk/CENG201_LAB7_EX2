public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    // TODO 1: Insert a student at the end.
    // Step 1: Create a new node.
    // Step 2: If the list is empty, update head and tail.
    // Step 3: Otherwise, connect the new node to the current tail.
    // Step 4: Update tail.
    public void insertEnd(Student student) {
        Node newNode = new Node(student);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // TODO 2: Search for a student using studentId.
    // Step 1: Start from head.
    // Step 2: Traverse the list.
    // Step 3: Compare each student's ID with the given ID.
    // Step 4: Return the student if found; otherwise return null.
    public Student search(int studentId) {
        Node current = head;

        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    // TODO 3: Update a student's grade.
    // Step 1: Search for the student while calling the search method.
    // Step 2: If found, update the grade and return true.
    // Step 3: Otherwise, return false.
    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);

        if (student != null) {
            student.grade = newGrade;
            return true;
        }

        return false;
    }

    // TODO 4: Delete a student using studentId.
    // Step 1: Search for the node.
    // Step 2: If the node is the head, update head.
    // Step 3: Otherwise, connect its previous node to its next node.
    // Step 4: If the node is the tail, update tail.
    // Step 5: Otherwise, update the next node's prev reference.
    // Step 6: Return true if deleted, false otherwise.
    public boolean delete(int studentId) {
        Node current = head;

        while (current != null) {
            if (current.data.studentId == studentId) {
                if (current == head) {
                    head = current.next;
                } else {
                    current.prev.next = current.next;
                }

                if (current == tail) {
                    tail = current.prev;
                } else {
                    current.next.prev = current.prev;
                }

                return true;
            }
            current = current.next;
        }

        return false;
    }

    // TODO 5: Display records from head to tail.
    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // TODO 6: Display records from tail to head.
    public void displayBackward() {
        Node current = tail;

        System.out.println("\nStudent Records (Backward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.prev;
        }
    }

    // TODO 7: Implement Selection Sort (iterative).
    // Step 1: Start from the head.
    // Step 2: Assume the current node contains the minimum grade.
    // Step 3: Traverse the remaining nodes to find the minimum grade.
    // Step 4: Swap the Student references in the two nodes.
    // Step 5: Move to the next node and repeat.
    public void selectionSort() {
        Node current = head;

        while (current != null) {
            Node minNode = current;
            Node runner = current.next;

            while (runner != null) {
                if (runner.data.grade < minNode.data.grade) {
                    minNode = runner;
                }
                runner = runner.next;
            }

            Student temp = current.data;
            current.data = minNode.data;
            minNode.data = temp;

            current = current.next;
        }
    }

    // TODO 8: Implement Insertion Sort (iterative).
    // Step 1: Start from the second node.
    // Step 2: Store the current student's information.
    // Step 3: Compare the current grade with previous grades.
    // Step 4: Swap the datas of each students
    // Step 5: Continue until the end of the list.
    public void insertionSort() {
        if (head == null) {
            return;
        }

        Node current = head.next;

        while (current != null) {
            Node temp = current;

            while (temp.prev != null && temp.prev.data.grade > temp.data.grade) {
                Student swap = temp.data;
                temp.data = temp.prev.data;
                temp.prev.data = swap;

                temp = temp.prev;
            }

            current = current.next;
        }
    }
}