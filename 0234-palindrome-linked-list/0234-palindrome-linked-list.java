/**
 * Definition for singly-linked list.
 * public class ListListNode {
 *     int val;
 *     ListListNode next;
 *     ListListNode() {}
 *     ListListNode(int val) { this.val = val; }
 *     ListListNode(int val, ListListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {

        ListNode fast = head ,slow = head , prev , nxt;
        while(fast != null && fast.next != null ){
            slow = slow.next;
            fast = fast.next.next;
        }

        prev = slow ;
        slow = slow.next;
        prev.next = null;

        while (slow != null ){
            nxt = slow.next;
            slow.next = prev;
            prev = slow;
            slow = nxt;
        }

        fast = head;
        slow = prev;

        while(slow != null){
            if(fast.val != slow.val) return false;
            slow= slow.next;
            fast = fast.next;
        }

        return true;
    }
}