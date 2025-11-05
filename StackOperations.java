import java.sql.SQLOutput;
import java.util.Scanner;

// Part A: Stack-Based Expression Conversion

class StackOperations {

    static class Stack {
        int top;
        int size;
        char[] arr;

        Stack(int s) {
            size = s;
            arr = new char[s];
            top = -1;
        }

        void push(char c) {
            if (top == size - 1) {
                System.out.println("Stack Overflow");
            } else {
                arr[++top] = c;
            }
        }

        char pop() {
            if (isEmpty()) {
                System.out.println("Stack Underflow");
                return '\0';
            } else {
                return arr[top--];
            }
        }

        char peek() {
            if (isEmpty()) return '\0';
            return arr[top];
        }

        boolean isEmpty() {
            return top == -1;
        }
    }


    // ---------- Main Method ----------
    // ---------- Menu System ----------
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter size of the stack: ");
        int size = input.nextInt();
        input.nextLine(); // consume newline

        Stack st = new Stack(size);
        int choice;

        do {
            System.out.println("\n====== STACK MENU ======");
            System.out.println("1. Push Element");
            System.out.println("2. Pop Element");
            System.out.println("3. Peek (View Top)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter character to push: ");
                    char c = input.next().charAt(0);
                    st.push(c);
                    break;

                case 2:
                    System.out.println(st.pop());
                    break;

                case 3:
                    System.out.println(st.peek());
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        input.close();
    }
}



// QueueOperations

class QueueOperations {

    // ----- Task 4: Queue Implementation -----
    static class Queue {
        private final int size;
        private final String[] items;
        private int front, rear;

        Queue(int size) {
            this.size = size;
            items = new String[size];
            front = -1;
            rear = -1;
        }

        // Enqueue operation
        void enqueue(String job) {
            if (rear == size - 1) {
                System.out.println("Queue is full! Cannot add: " + job);
                return;
            }
            if (front == -1)
                front = 0; // first element
            items[++rear] = job;
            System.out.println("Enqueued: " + job);
            display();
        }

        // Dequeue operation
        void dequeue() {
            if (isEmpty()) {
                System.out.println("Queue is empty! No job to process.");
                return;
            }
            System.out.println("Processing (Dequeued): " + items[front]);

            if (front == rear) {
                // Queue becomes empty
                front = rear = -1;
            } else {
                front++;
            }

            display();
        }

        // Peek operation
        void peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty!");
            } else {
                System.out.println("Next job: " + items[front]);
            }
        }

        // Check if empty
        boolean isEmpty() {
            return front == -1;
        }

        // Display current queue
        void display() {
            if (isEmpty()) {
                System.out.println("Queue: []");
                return;
            }
            System.out.print("Queue: [");
            for (int i = front; i <= rear; i++) {
                System.out.print(items[i]);
                if (i < rear) System.out.print(", ");
            }
            System.out.println("]");
        }
    }

    // ----- Task 5: Application Scenario -----

    // ----- Main Menu System -----
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the queue: ");
        int size = sc.nextInt();
        sc.nextLine(); // consume newline

        Queue printerQueue = new Queue(size);

        int choice;
        do {
            System.out.println("\n====== Printer Queue Menu ======");
            System.out.println("1. Enqueue (Add Job)");
            System.out.println("2. Dequeue (Process Job)");
            System.out.println("3. Peek (View Next Job)");
            System.out.println("4. Display Queue");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter document name to enqueue: ");
                    String job = sc.nextLine();
                    printerQueue.enqueue(job);
                    break;

                case 2:
                    printerQueue.dequeue();
                    break;

                case 3:
                    printerQueue.peek();
                    break;

                case 4:
                    printerQueue.display();
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}