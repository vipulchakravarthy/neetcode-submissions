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
    public boolean isValidBST(TreeNode root) {
        return helper(root, null, null);
    }

    private boolean helper(TreeNode node, TreeNode leftMax, TreeNode rightMin) {
        if(node == null) {
            return true;
        }

        if(leftMax != null && node.val <= leftMax.val) {
            return false;
        } 

        if(rightMin != null && node.val >= rightMin.val) {
            return false;
        }

        return helper(node.left, leftMax, node) && helper(node.right, node, rightMin);
    }
}
