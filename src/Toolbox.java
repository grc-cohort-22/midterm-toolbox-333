import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;

public class Toolbox {

  /**
   * Finds the length of a singly linked list given the head.
   *
   * @param head the head node of the singly linked list
   * @return the number of nodes in the list
   * @throws IllegalArgumentException if the head is null
   */
  public static int length(SingleNode head) {
    if (head == null) {
      throw new IllegalArgumentException("Head cannot be null.");
    }

    // Create a node to traverse the linked list
    SingleNode curr = head;
    int length = 0;

    while (curr != null) {
      // Increment length
      length++;

      // Move pointer to next node
      curr = curr.next;
    }

    // Return the accumulated length of the linked list
    return length; 
  }

  /**
   * Finds the tail of a singly linked list given the head.
   *
   * @param head the head node of the singly linked list
   * @return the tail node of the list, or null if the list is empty
   * @throws IllegalArgumentException if the head is null
   */
  public static SingleNode findTail(SingleNode head) {
    if (head == null) {
      throw new IllegalArgumentException("Head cannot be null.");
    }
    
    // Create a pointer to traverse the linked list
    SingleNode curr = head;

    // Traverse the linked list stopping before hitting null
    while (curr.next != null) {
      // Move current pointer
      curr = curr.next;
    }

    // Current will stop before hitting null, therefore it's the tail
    return curr; 
  }

  /**
   * Finds the head of a doubly linked list given the tail.
   *
   * @param tail the tail node of the doubly linked list
   * @return the head node of the list, or null if the list is empty
   * @throws IllegalArgumentException if the tail is null
   */
  public static DoubleNode findHead(DoubleNode tail) {
    if (tail == null) {
      throw new IllegalArgumentException("Tail cannot be null.");
    }

    // Create a pointer to track the current node
    DoubleNode curr = tail;

    // Traverse the doubly linked list back to the head
    while (curr.prev != null) {
      // Move current back
      curr = curr.prev;
    }

    // Current will stop at the head, therefore we return it
    return curr; 
  }

  /**
   * Counts the occurrences of values in a linked list.
   *
   * @param head the head node of the linked list
   * @return a map where the keys are the values in the list, and the values are the counts of occurrences
   * @throws IllegalArgumentException if the head is null
   */
  public static Map<Integer, Integer> countOccurrences(SingleNode head) {
    if (head == null) {
      throw new IllegalArgumentException("Head cannot be null.");
    }

    // Create a pointer to traverse the linked list
    SingleNode curr = head;
    
    // Create a map to track occurrences
    Map<Integer, Integer> ocurMap = new HashMap<>();

    // Traverse the linked list adding values tot he occurrances map
    while (curr != null) {
      // Add to count if already existing, otherwise default to 0
      ocurMap.put(curr.data, ocurMap.getOrDefault(curr.data, 0) + 1);

      // Traverse current pointer to next
      curr = curr.next;
    }

    // Return the populated occurrances map
    return ocurMap; 
  }

  /**
   * Removes a node from a doubly linked list.
   *
   * @param node the node to remove
   * @throws IllegalArgumentException if the node is null
   */
  public static void removeNode(DoubleNode node) {
    if (node == null) {
      throw new IllegalArgumentException("Node cannot be null.");
    }
    // Link previous node to next node
    if (node.prev != null) {
        node.prev.next = node.next;
    }

    // Link next node to previous node
    if (node.next != null) {
        node.next.prev = node.prev;
    }

    // fully detach node
    node.prev = null;
    node.next = null;
  }

  /**
   * Finds the nth element in a singly linked list.
   *
   * @param head the head node of the singly linked list
   * @param n the index of the element to find (0-based)
   * @return the nth node, or null if the index is out of bounds
   * @throws IllegalArgumentException if the head is null or n is negative
   */
  public static SingleNode findNthElement(SingleNode head, int n) {
    if (head == null || n < 0) {
      throw new IllegalArgumentException("Head cannot be null and n cannot be negative.");
    }
    // Variable to decrement iterations
    int count = n;

    // Pointer to traverse the linked list
    SingleNode curr = head;

    // Traverse while our count != 0 and our current pointer is not null
    while (curr != null && count != 0) {
      // Move current pointer
      curr = curr.next;

      // Decrement counter
      count--;
    }

    // Return null or the found element based on if we found it
    if (count != 0) {
      return null;
    } else {
      return curr;
    }
  }

  /**
   * Inserts a new node into a singly linked list given a pointer to a node in the middle of the list.
   *
   * @param node the node after which the new node is to be inserted
   * @param newNode the new node to insert
   * @throws IllegalArgumentException if either node or newNode is null
   */
  public static void insertNode(SingleNode node, SingleNode newNode) {
    if (node == null || newNode == null) {
      throw new IllegalArgumentException("Node and newNode cannot be null.");
    }
    if (node.next == null) {
      node.next = newNode;
    } else {
      SingleNode temp = node.next;
      node.next = newNode;
      newNode.next = temp;
    }
  }

  /**
   * Removes all nodes that are strictly larger than their next neighbor in the original list, except for the head.
   * The head is never removed.
   * 
   * The removals are done in-place.
   * 
   * Example:
   * Input: 5 -> 7 -> 6 -> 20 -> 4 -> 4
   * Output: 5 -> 6 -> 4 -> 4
   * 
   * Explanation: 7 is greater than 6 and 20 is greater than 4, so these nodes are removed.
   *
   * @param head the head of the list
   * @throws IllegalArgumentException if the head is null
   */
  public static void removeGiants(SingleNode head) {
    if (head == null) {
      throw new IllegalArgumentException("Head cannot be null.");
    }
    SingleNode curr = head;
    if (head.next != null) {
      while (curr.next.next != null) {
        if (curr.next.data > curr.next.next.data) {
          curr.next = curr.next.next;
        }
        curr = curr.next;
      }
    }
  }


    /**
     * Triples the value of every element in a queue in-place.
     * 
     * Only O(1) space should be used.
     * 
     * You can assume the queue will have first-in-first-out behavior.
     *
     * Example:
     * Input: [5, 3, 2, 7] 
     * Result: [15, 9, 6, 21]
     *
     * @param queue the queue to modify
     * @throws IllegalArgumentException if the queue is null
     */
    public static void tripleValues(Queue<Integer> queue) {
      if (queue == null) {
        throw new IllegalArgumentException("Queue cannot be null");
      }
      int size = queue.size();
      for (int i = 0; i < size; i++) {
          queue.offer(queue.poll() * 3);
      }
    }


  /**
   * Rotates a queue to the left by the specified number of positions in-place.
   * 
   * The first k elements of the queue are moved to the end, preserving the order
   * of all elements.
   * 
   * Only O(1) space should be used.
   * 
   * You can assume the queue will have first-in-first-out behavior.
   *
   * Example:
   * Given a queue [1, 2, 3, 4, 5] and k = 2, the result will be [3, 4, 5, 1, 2].
   *
   * @param queue the queue to rotate
   * @param k the number of positions to rotate to the left
   * @throws IllegalArgumentException if the queue is null or k is negative
   */
  public static void rotateQueueLeft(Queue<Integer> queue, int k) {
    if (queue == null || k < 0) {
      throw new IllegalArgumentException("Queue cannot be null and k cannot be negative.");
    }
    for (int i = 0; i < k; i++) {
        queue.offer(queue.poll());
    }
  }

  /**
   * Checks if a string has balanced parentheses using a stack.
   * 
   * A string is considered to have balanced parentheses if each opening parenthesis
   * '(' has a corresponding closing parenthesis ')', and the parentheses are correctly nested.
   *
   * Example:
   * - Input: "(()())" -> Returns true
   * - Input: "(()" -> Returns false
   * - Input: ")" -> Returns false
   *
   * @param input the string to check
   * @return true if the string has balanced parentheses, false otherwise
   * @throws IllegalArgumentException if the input string is null
   */
  public static boolean hasBalancedParentheses(String input) {
    if (input == null) {
      throw new IllegalArgumentException("Input string cannot be null.");
    }
    if (input.length() % 2 != 0) {
      return false;
    }
    Stack<Character> parens = new Stack<>();
    for (Character x : input.toCharArray()) {
      if (x == '(') {
        parens.add(x);
      } else {
        if (parens.isEmpty()) {
          return false;
        } else {
          parens.pop();
        }
      }
    }
    if (parens.isEmpty()) {
      return true;
    } else {
      return false;
    }
  }

  /**
   * Returns the name of the person who has the highest score associated with them in a map.
   * 
   * The keys hold the names of the players and the values hold the scores. 
   * 
   * For example: 
   * {
   *  "Lewis": 20,
   *  "Yuki": 23,
   *  "Kimi": 16
   * }
   * 
   * Yuki has the highest score.
   * 
   * In the event of a tie, the person whose name comes first lexicographically (alphabetically) should
   * be returned.
   * 
   * @param scores
   * @return the person with the highest score, or the first person lexicographically if there is a tie
   * @throws IllegalArgumentException if the scores are null or empty
   */
  public static String topScorer(Map<String, Integer> scores) {
    if (scores == null || scores.isEmpty()) {
      throw new IllegalArgumentException("Scares cannot be null or empty");
    }
    String hName = "";
    int hScore = Integer.MIN_VALUE;
    for (Map.Entry<String, Integer> entry: scores.entrySet()) {
      if (entry.getValue() >= hScore) {
        if (entry.getValue() > hScore) {
          hName = entry.getKey();
          hScore = entry.getValue();
        } else {
          if (entry.getKey().compareTo(hName) < 0) {
            hName = entry.getKey();
          }
        }
      }
    }
    return hName;
  }
}