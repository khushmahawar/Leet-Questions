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
    private int diameter(TreeNode root){
        if(root==null)return 0;
        int left=diameter(root.left);
        int right=diameter(root.right);
        return 1+Math.max(left,right);
    }
    public boolean isBalanced(TreeNode root) {
        if(root==null)return true;
        int left=diameter(root.left);
        int right=diameter(root.right);
        if(Math.abs(left-right)>1)return false;
        return isBalanced(root.left)&&isBalanced(root.right);
    }
}