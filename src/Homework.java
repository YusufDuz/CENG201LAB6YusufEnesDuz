
// Yusuf Enes Düz 240444043

// A. Operation Complexity Analysis

// Insert at beginning:
// Singly Linked List: O(1)
// Doubly Linked List: O(1)
// Stack: O(1)
// Queue: O(1)

// Insert at end:
// Singly Linked List: O(n)
// Doubly Linked List: O(1)
// Stack: O(1)
// Queue: O(1)

// Delete from beginning:
// Singly Linked List: O(1)
// Doubly Linked List: O(1)
// Stack: O(1)
// Queue: O(1)

// Delete from end:
// Singly Linked List: O(n)
// Doubly Linked List: O(1)
// Stack: O(1) for standard top deletion
// Queue: Not a standard operation

// Access middle: O(n) for all structures
// Search: O(n) for all structures
// Peek: O(1) for all structures


// B. Scenarios

// Scenario 1:
// Singly Linked List
// Insert: O(1)
// Delete: O(1)

// Scenario 2:
// Doubly Linked List
// It allows forward and backward movement.
// Delete last: O(1) in doubly linked list.
// Delete last: O(n) in singly linked list.

// Scenario 3:
// Queue
// Insertion: O(1)
// Deletion: O(1)
// Queue uses FIFO.
// Stack is inappropriate because it uses LIFO.


// C. Sequence

// 1. Insert 5: O(1)
// 2. Insert 60: O(n)
// 3. Delete 30: O(n)
// 4. Search 40: O(n)
// 5. Delete last: O(n)
// 6. Access middle: O(n)

// b. Traversal is needed for all operations except
// inserting and deleting at the beginning.

// c. Doubly Linked List with head and tail:
// Deleting the last element is O(1).

// d. With 10,000 elements, traversal operations
// become more expensive.

