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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int count = 0;
        ListNode cur = head;

        while(cur != null){
            count ++;
            cur = cur.next;
        }

        int removeInd = count - n;
        if(removeInd == 0){
            return head.next;
        }

        cur = head;
        for(int i = 0; i < count - 1; i++){
            if((i+1) == removeInd){
                cur.next = cur.next.next;
                break;
            }
            cur = cur.next;
        }
        return head;
    }
}
