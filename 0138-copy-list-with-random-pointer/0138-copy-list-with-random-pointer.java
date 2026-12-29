/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        // Step 1: Insert copied nodes in between
        Node temp = head;

        while (temp != null) {
            Node copy = new Node(temp.val);

            copy.next = temp.next;
            temp.next = copy;

            temp = temp.next.next;
        }

        // Step 2: Assign random pointers
        temp = head;

        while (temp != null) {
            if (temp.random != null) {
                temp.next.random = temp.random.next;
            }

            temp = temp.next.next;
        }

        // Step 3: Separate original and copied lists
        Node dummy = new Node(-1);
        Node copyCurr = dummy;

        temp = head;

        while (temp != null) {
            Node copy = temp.next;

            // Restore original list
            temp.next = copy.next;

            // Build copied list
            copyCurr.next = copy;

            copyCurr = copy;

            temp = temp.next;
        }

        return dummy.next;
    }
}