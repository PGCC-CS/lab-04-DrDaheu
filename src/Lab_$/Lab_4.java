package Lab_$;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/**
 * PCB (Process Control Block) Queue Demo
 * Simulates a simple OS scheduler with a Ready Queue and Wait Queue.
 */
public class Lab_4 {

    // -------------------------------------------------------------------------
    // Inner class: PCB
    // -------------------------------------------------------------------------
    static class PCB {
        int pid;       // Process ID
        PCB next;      // Link to next PCB in queue

        PCB(int pid) {
            this.pid = pid;
            this.next = null;
        }
    }

    // -------------------------------------------------------------------------
    // Inner class: PCBQueue  (singly-linked queue with head & tail pointers)
    // -------------------------------------------------------------------------
    static class PCBQueue {
        PCB head;
        PCB tail;
        String name;

        PCBQueue(String name) {
            this.name = name;
            this.head = null;
            this.tail = null;
        }

        /** Returns true if the queue is empty. */
        boolean isEmpty() {
            return head == null;
        }

        /** Adds a PCB to the rear of the queue. */
        void enqueue(PCB pcb) {
            pcb.next = null;
            if (isEmpty()) {
                head = tail = pcb;
            } else {
                tail.next = pcb;
                tail = pcb;
            }
        }

        /** Removes and returns the PCB at the head of the queue. Returns null if empty. */
        PCB dequeue() {
            if (isEmpty()) return null;
            PCB removed = head;
            head = head.next;
            if (head == null) tail = null;
            removed.next = null;
            return removed;
        }

        /** Peeks at the PID at the head without removing it. */
        int peekPID() {
            return isEmpty() ? -1 : head.pid;
        }

        /** Returns a comma-separated list of all PIDs. */
        String display() {
            if (isEmpty()) return "(empty)";
            StringBuilder sb = new StringBuilder();
            PCB current = head;
            while (current != null) {
                sb.append(current.pid);
                if (current.next != null) sb.append(", ");
                current = current.next;
            }
            return sb.toString();
        }
    }

    // -------------------------------------------------------------------------
    // Main
    // -------------------------------------------------------------------------
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PCBQueue readyQueue = new PCBQueue("Ready Queue");
        PCBQueue waitQueue  = new PCBQueue("Wait Queue");

        // --- Initial Population ---
        System.out.println("==============================================");
        System.out.println("   PCB Queue Demo - OS Scheduler Simulation");
        System.out.println("==============================================");
        System.out.println("You will enter PIDs one at a time.");
        System.out.println("They will alternate: Wait Queue first, then Ready Queue.");
        System.out.println("(Enter a non-positive number or non-integer to stop.)\n");

        boolean addToWait = true; // first PID goes to Wait Queue
        while (true) {
            System.out.print("Enter a PID (positive integer) or 0 to stop: ");
            if (!scanner.hasNextInt()) {
                scanner.next(); // consume bad token
                System.out.println("Invalid input. Stopping data entry.\n");
                break;
            }
            int pid = scanner.nextInt();
            if (pid <= 0) {
                System.out.println("Stopping data entry.\n");
                break;
            }
            PCB newPCB = new PCB(pid);
            if (addToWait) {
                waitQueue.enqueue(newPCB);
                System.out.println("  -> PID " + pid + " added to the Wait Queue.");
            } else {
                readyQueue.enqueue(newPCB);
                System.out.println("  -> PID " + pid + " added to the Ready Queue.");
            }
            addToWait = !addToWait; // alternate
        }

        // --- Menu Loop ---
        boolean running = true;
        while (running) {
            System.out.println("----------------------------------------------");
            System.out.println("              Utility Menu");
            System.out.println("----------------------------------------------");
            System.out.println(" 1.) Add a PCB to the Ready Queue  - Move head of Wait Queue to rear of Ready Queue.");
            System.out.println(" 2.) Add a PCB to the Wait Queue   - Move head of Ready Queue to rear of Wait Queue.");
            System.out.println(" 3.) Run a process                 - Remove head of Ready Queue (process executed).");
            System.out.println(" 4.) Display all of the Processes");
            System.out.println(" 5.) Display the Ready Queue");
            System.out.println(" 6.) Display the Wait Queue");
            System.out.println(" 7.) Exit");
            System.out.println("----------------------------------------------");
            System.out.print("Please make a selection: ");

            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Invalid selection. Please enter a number 1-7.\n");
                continue;
            }
            int choice = scanner.nextInt();
            System.out.println();

            switch (choice) {

                case 1: // Move head of Wait Queue -> rear of Ready Queue
                    if (waitQueue.isEmpty()) {
                        System.out.println("Wait Queue is empty. No PCB to move.\n");
                    } else {
                        PCB moved = waitQueue.dequeue();
                        readyQueue.enqueue(moved);
                        System.out.println("PID " + moved.pid + " moved from Wait Queue to the rear of the Ready Queue.\n");
                    }
                    break;

                case 2: // Move head of Ready Queue -> rear of Wait Queue
                    if (readyQueue.isEmpty()) {
                        System.out.println("Ready Queue is empty. No PCB to move.\n");
                    } else {
                        PCB moved = readyQueue.dequeue();
                        waitQueue.enqueue(moved);
                        System.out.println("PID " + moved.pid + " moved from Ready Queue to the rear of the Wait Queue.\n");
                    }
                    break;

                case 3: // Remove head of Ready Queue (process runs)
                    if (readyQueue.isEmpty()) {
                        System.out.println("Ready Queue is empty. No process to run.\n");
                    } else {
                        PCB ran = readyQueue.dequeue();
                        System.out.println("Process PID " + ran.pid + " has been executed and removed from the Ready Queue.\n");
                    }
                    break;

                case 4: // Display both queues
                    System.out.println("The processes on both queues are:");
                    String allPIDs = combinedDisplay(readyQueue, waitQueue);
                    System.out.println(allPIDs + "\n");
                    break;

                case 5: // Display Ready Queue
                    System.out.println("The processes on the ready queue are:");
                    System.out.println(readyQueue.display() + "\n");
                    break;

                case 6: // Display Wait Queue
                    System.out.println("The processes on the wait queue are:");
                    System.out.println(waitQueue.display() + "\n");
                    break;

                case 7: // Exit
                    System.out.println("Exiting PCB Queue Demo. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid selection. Please enter a number 1-7.\n");
            }
        }

        scanner.close();
    }

    // -------------------------------------------------------------------------
    // Helper: combine both queues' PIDs into one comma-separated string
    // -------------------------------------------------------------------------
    static String combinedDisplay(PCBQueue readyQueue, PCBQueue waitQueue) {
        boolean readyEmpty = readyQueue.isEmpty();
        boolean waitEmpty  = waitQueue.isEmpty();

        if (readyEmpty && waitEmpty) return "(both queues are empty)";

        StringBuilder sb = new StringBuilder();
        if (!readyEmpty) sb.append(readyQueue.display());
        if (!readyEmpty && !waitEmpty) sb.append(", ");
        if (!waitEmpty)  sb.append(waitQueue.display());
        return sb.toString();
    }
}