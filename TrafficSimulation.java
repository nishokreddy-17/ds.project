package traffic;
import java.util.*;

// ---------- VEHICLE ----------
class Vehicle {
    String number, type, state;
    int penalty = 0;
    int priority;

    Vehicle(String n, String t, String s) {
        number = n;
        type = t;
        state = s;
       
    }

    public String toString() {
        return number + " | " + type + " | " + state +
                " | Penalty: " + penalty +
                " | Priority: " + priority;
    }
}

// ---------- NODE ----------
class Node {
    Vehicle data;
    Node next;

    Node(Vehicle v) {
        data = v;
        next = null;
    }
}

// ---------- MAIN CLASS ----------
public class TrafficSimulation {

    // ---------- QUEUE ----------
    static Node front = null, rear = null;

    static void enqueue(Vehicle v) {
        Node newNode = new Node(v);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    static Vehicle dequeue() {
        if (front == null) {
            System.out.println("Queue Empty");
            return null;
        }

        Vehicle v = front.data;
        front = front.next;

        if (front == null) rear = null;

        return v;
    }

    static void displayQueue() {
        Node temp = front;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    // ---------- STACK ----------
    static Node top = null;

    static void push(Vehicle v) {
        Node newNode = new Node(v);
        newNode.next = top;
        top = newNode;
    }

    static Vehicle pop() {
        if (top == null) return null;

        Vehicle v = top.data;
        top = top.next;
        return v;
    }

    // ---------- SEARCH ----------
    static Vehicle search(String number) {
        Node temp = front;

        while (temp != null) {
            if (temp.data.number.equalsIgnoreCase(number)) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }

    // ---------- SORT BY PRIORITY ----------
    static void sortByPriority() {
        if (front == null) return;

        for (Node i = front; i != null; i = i.next) {
            for (Node j = i.next; j != null; j = j.next) {
                if (i.data.priority < j.data.priority) {
                    Vehicle temp = i.data;
                    i.data = j.data;
                    j.data = temp;
                }
            }
        }
    }

    // ---------- SORT BY PENALTY ----------
    static void sortByPenalty() {
        if (front == null) return;

        for (Node i = front; i != null; i = i.next) {
            for (Node j = i.next; j != null; j = j.next) {
                if (i.data.penalty < j.data.penalty) {
                    Vehicle temp = i.data;
                    i.data = j.data;
                    j.data = temp;
                }
            }
        }
    }

    // ---------- MAIN ----------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Add vehicles
        enqueue(new Vehicle("AP123", "Car", "AP"));
        enqueue(new Vehicle("TS456", "Bike", "TS"));
        enqueue(new Vehicle("KA789", "Truck", "KA"));

        System.out.println("Initial Queue:");
        displayQueue();

        // SEARCH
        System.out.println("\nSearching for TS456:");
        Vehicle found = search("TS456");
        if (found != null)
            System.out.println("Found: " + found);
        else
            System.out.println("Vehicle Not Found");

        // SORT BY PRIORITY
        System.out.println("\nAfter Sorting by Priority:");
        sortByPriority();
        displayQueue();

        // Assign penalties (sample)
        front.data.penalty = 50;
        if (front.next != null) front.next.data.penalty = 20;
        if (front.next != null && front.next.next != null)
            front.next.next.data.penalty = 80;

        // SORT BY PENALTY
        System.out.println("\nAfter Sorting by Penalty:");
        sortByPenalty();
        displayQueue();

        // DEQUEUE
        System.out.println("\nAfter Dequeue:");
        dequeue();
        displayQueue();

        sc.close();
    }
}