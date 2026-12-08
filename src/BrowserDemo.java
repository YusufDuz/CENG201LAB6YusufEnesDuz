
// Yusuf Enes Düz 240444043

class Node {
    String data;
    Node next;

    public Node(String data) {
        this.data = data;
        this.next = null;
    }
}

class Stack {

    private Node top;

    public Stack() {
        top = null;
    }

    public void push(String value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    public String pop() {
        if (isEmpty()) {
            return null;
        }

        String value = top.data;
        top = top.next;
        return value;
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        }

        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = top;

        while (current != null) {
            System.out.print(current.data);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }
}

class BrowserHistory {

    private Stack backStack;
    private Stack forwardStack;
    private String currentPage;

    public BrowserHistory() {
        backStack = new Stack();
        forwardStack = new Stack();
        currentPage = null;
    }

    public void visit(String url) {
        if (currentPage != null) {
            backStack.push(currentPage);
        }

        currentPage = url;
        clearStack(forwardStack);

        System.out.println("Visited: " + currentPage);
    }

    public void goBack() {
        if (backStack.isEmpty()) {
            System.out.println("Cannot go back!");
            return;
        }

        forwardStack.push(currentPage);
        currentPage = backStack.pop();

        System.out.println("Went back to: " + currentPage);
    }

    public void goForward() {
        if (forwardStack.isEmpty()) {
            System.out.println("Cannot go forward!");
            return;
        }

        backStack.push(currentPage);
        currentPage = forwardStack.pop();

        System.out.println("Went forward to: " + currentPage);
    }

    public void displayCurrentPage() {
        if (currentPage == null) {
            System.out.println("No page is open.");
        } else {
            System.out.println("Current page: " + currentPage);
        }
    }

    private void clearStack(Stack stack) {
        while (!stack.isEmpty()) {
            stack.pop();
        }
    }

    public void displayHistory() {
        System.out.println("\n========== BROWSER HISTORY ==========");

        System.out.println("Current page: " + currentPage);

        System.out.print("Back stack (top -> bottom): ");
        backStack.display();

        System.out.print("Forward stack (top -> bottom): ");
        forwardStack.display();

        System.out.println("=====================================");
    }
}

public class BrowserDemo {

    public static void main(String[] args) {

        BrowserHistory browser = new BrowserHistory();

        browser.visit("google.com");
        browser.visit("youtube.com");
        browser.goBack();

        browser.visit("Facebook.com");
        browser.goBack();

        browser.goForward();

        browser.visit("stackoverflow.com");

        browser.displayCurrentPage();

        browser.displayHistory();
    }
}

// D. ANALYSIS

// 1. Current page after each operation:
//
// Initial state: No page
// Visit Google: google.com
// Visit YouTube: youtube.com
// Go back: google.com
// Visit Facebook: Facebook.com
// Go back: google.com
// Go forward: Facebook.com
// Visit StackOverflow: stackoverflow.com

// 2. The forward stack becomes empty.

// 3. Stacks are suitable because they follow LIFO order.

// 4. Time Complexity:
//
// push()       Best: O(1)    Worst: O(1)
// pop()         Best: O(1)    Worst: O(1)
// peek()        Best: O(1)    Worst: O(1)
// visit()       Best: O(1)    Worst: O(n)
// goBack()      Best: O(1)    Worst: O(1)
// goForward()   Best: O(1)    Worst: O(1)
