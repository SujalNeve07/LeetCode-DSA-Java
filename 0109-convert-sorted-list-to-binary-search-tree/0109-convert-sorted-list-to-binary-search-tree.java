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
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode sortedListToBST(ListNode head) {
        //List with no node
        if(head==null)
        {
            return null;
        }

        //List with single node
        if(head.next==null)
        {
            return new TreeNode(head.val);
        }

        //Finding the middle node to get the roor
        ListNode slow = head;
        ListNode fast = head;
        ListNode mid = slow;

        while(fast!=null && fast.next!=null)
        {
            mid = slow;
            fast = fast.next.next;
            slow = slow.next;
        }
    /// Root found
        TreeNode node = new TreeNode(slow.val);

        mid.next = null;
        node.left = sortedListToBST(head);
        node.right = sortedListToBST(slow.next);

        return node;

        
    }
}