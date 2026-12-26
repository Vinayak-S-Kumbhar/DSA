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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        List<Integer> list = new ArrayList<>();

        ListNode curr = head;
        while(curr != null){
            list.add(curr.val);
            curr = curr.next;
        }

        left -= 1;
        right -= 1;

        while(left <= right){
            int n = list.get(left);
            list.set(left, list.get(right));
            list.set(right , n);

            left++;
            right--;
        }
            
        curr = head;

        int i = 0;
        while(curr != null){
            curr.val = list.get(i);
            curr = curr.next;
            i++;
        }
        return head;
    }
}