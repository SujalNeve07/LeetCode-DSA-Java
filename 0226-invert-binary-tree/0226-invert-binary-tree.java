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
    public TreeNode invertTree(TreeNode root) {
        // if(root == null)
        // {
        //     return null;
        // }

        // final Queue<TreeNode> queue = new LinkedList<>();
        // // first add the root node
        // queue.add(root);


        // // Loop through the subtrees
        // while(!queue.isEmpty())
        // {
        //     final TreeNode node = queue.poll();

        //     // Swap the nodes
        //     final TreeNode temp = node.left;
        //     node.left = node.right;
        //     node.right = temp;

        //     // Add the left and right of this node to the queue
        //     if(node.left != null)
        //     {
        //         queue.add(node.left);
        //     }
        //     if(node.right!=null)
        //     {
        //         queue.add(node.right);
        //     }
        // }
        // return root;



        //  Implementation with recursion

        if(root==null)
        {
            return null;
        }
            TreeNode left = invertTree(root.left);
            TreeNode right = invertTree(root.right);

            root.left = right;
            root.right = left;
        

        return root;
    }
}