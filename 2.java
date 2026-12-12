import java.util.Scanner;

class Stack {
    int a[] = new int[10];
    int top = -1;

    void push(int n) {
        if (top == 9)
            System.out.println("Stack overflow");
        else
            a[++top] = n;
    }

    void pop() {
        if (top == -1)
            System.out.println("Stack underflow");
        else
            System.out.println("Popped element: " + a[top--]);
    }

    void display() {
        if (top == -1) {
            System.out.println("Stack is empty!");
        } else {
            System.out.println("Stack elements:");
            for (int i = top; i >= 0; i--) {
                System.out.println(a[i]);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack s = new Stack();
        int ch, n;

        do {
            System.out.println("1. Push 2. Pop 3. Display 4. Exit");
            System.out.println("Enter choice:");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter element: ");
                    n = sc.nextInt();
                    s.push(n);
                    break;
                case 2:
                    s.pop();
                    break;
                case 3:
                    s.display();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (ch != 4);

        sc.close();
    }
}
