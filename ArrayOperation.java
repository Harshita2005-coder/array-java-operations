import java.util.Scanner;

public class ArrayOperation {

    static int n;

    // Function to create array
    static void create(int arr[], Scanner sc) {
        System.out.println("Enter number of elements:");
        n = sc.nextInt();

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
    }

    // Function to display array
    static void display(int arr[]) {
        System.out.println("Array elements are:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Insert at beginning
    static void insertBeginning(int arr[], int element) {
        if (n >= arr.length) {
            System.out.println("Array is full! Cannot insert.");
            return;
        }
        for (int i = n; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = element;
        n++;
    }

    // Insert at random position
    static void insertPosition(int arr[], int pos, int element) {
        if (n >= arr.length) {
            System.out.println("Array is full! Cannot insert.");
            return;
        }
        if (pos < 0 || pos > n) {
            System.out.println("Invalid position!");
            return;
        }
        for (int i = n; i > pos; i--) {
            arr[i] = arr[i - 1];
        }
        arr[pos] = element;
        n++;
    }

    // Insert at end
    static void insertEnd(int arr[], int element) {
        if (n >= arr.length) {
            System.out.println("Array is full! Cannot insert.");
            return;
        }
        arr[n] = element;
        n++;
    }

    // Delete from beginning
    static void deleteBeginning(int arr[]) {
        if (n <= 0) {
            System.out.println("Array is empty! Cannot delete.");
            return;
        }
        for (int i = 0; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }
        n--;
    }

    // Delete from random position
    static void deletePosition(int arr[], int pos) {
        if (n <= 0) {
            System.out.println("Array is empty! Cannot delete.");
            return;
        }
        if (pos < 0 || pos >= n) {
            System.out.println("Invalid position!");
            return;
        }
        for (int i = pos; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }
        n--;
    }

    // Delete from end
    static void deleteEnd(int arr[]) {
        if (n <= 0) {
            System.out.println("Array is empty! Cannot delete.");
            return;
        }
        n--;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int arr[] = new int[50];
        int choice, element, pos;

        create(arr, sc);

        System.out.println("1.Insert Beginning");
        System.out.println("2.Insert Position");
        System.out.println("3.Insert End");
        System.out.println("4.Delete Beginning");
        System.out.println("5.Delete Position");
        System.out.println("6.Delete End");

        System.out.println("Enter choice:");
        choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.println("Enter element:");
                element = sc.nextInt();
                insertBeginning(arr, element);
                break;

            case 2:
                System.out.println("Enter position:");
                pos = sc.nextInt();
                System.out.println("Enter element:");
                element = sc.nextInt();
                insertPosition(arr, pos, element);
                break;

            case 3:
                System.out.println("Enter element:");
                element = sc.nextInt();
                insertEnd(arr, element);
                break;

            case 4:
                deleteBeginning(arr);
                break;

            case 5:
                System.out.println("Enter position:");
                pos = sc.nextInt();
                deletePosition(arr, pos);
                break;

            case 6:
                deleteEnd(arr);
                break;

            default:
                System.out.println("Invalid choice");
        }

        display(arr);
    }
}