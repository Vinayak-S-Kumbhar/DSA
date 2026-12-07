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
    public ListNode middleNode(ListNode head) {
        ListNode curr = head;

        int length = 0;

        while(curr != null){
            length++;
            curr = curr.next;
        }

        int n = 0;
        curr = head;
        while(n != length / 2){
            curr = curr.next;
            n++;
        }

        return curr;
    }
}