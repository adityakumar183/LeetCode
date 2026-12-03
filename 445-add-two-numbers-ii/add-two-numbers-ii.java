/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode list1, ListNode list2) {
        Stack<Integer> st1 = new Stack<>();
        Stack<Integer> st2 = new Stack<>();

        while (list1 != null) {
            st1.push(list1.val);
            list1 = list1.next;
        }

        while (list2 != null) {
            st2.push(list2.val);
            list2 = list2.next;
        }

        int carry = 0;
        ListNode head = null;

        while (st1.size() > 0 || st2.size() > 0 || carry != 0) {
            int sum = carry;

            if (st1.size() > 0) {
                sum += st1.pop();
            }

            if (st2.size() > 0) {
                sum += st2.pop();
            }

            carry = sum / 10;

            ListNode node = new ListNode(sum % 10);
            node.next = head;
            head = node;
        }
        return head;
    }
}