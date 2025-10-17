import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SinglyLinkedList {
    Node head;

    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null)
                current = current.next;
            current.next = newNode;
        }
    }

    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    public int sum() {
        int total = 0;
        Node current = head;
        while (current != null) {
            total += current.data;
            current = current.next;
        }
        return total;
    }
}

public class PrimeLinkedList {

    // Check if number is prime
    public static boolean isPrime(int num) {
        if (num < 2) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false;
        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    // Check if number contains digit '3'
    public static boolean hasDigitThree(int num) {
        return String.valueOf(num).contains("3");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n (less than 1,000,000): ");
        int n = sc.nextInt();

        SinglyLinkedList primeList = new SinglyLinkedList();
        SinglyLinkedList digitThreeList = new SinglyLinkedList();

        // Populate prime numbers
        for (int i = 0; i <= n; i++) {
            if (isPrime(i)) {
                primeList.insert(i);
                if (hasDigitThree(i)) {
                    digitThreeList.insert(i);
                }
            }
        }

        System.out.println("\nPrime numbers up to " + n + ":");
        primeList.display();

        System.out.println("\nPrime numbers with digit '3':");
        digitThreeList.display();

        System.out.println("\nSum of primes containing digit '3' = " + digitThreeList.sum());
    }
}
}