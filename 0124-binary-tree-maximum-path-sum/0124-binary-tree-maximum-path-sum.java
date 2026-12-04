class Solution {
    int max = Integer.MIN_VALUE;
    public int maxi(TreeNode root) {
        if (root == null) return 0;
        int left = Math.max(0, maxi(root.left));
        int right = Math.max(0, maxi(root.right));
        max = Math.max(max, left + right + root.val);
        return root.val + Math.max(left, right);
    }
    public int maxPathSum(TreeNode root) {
        maxi(root);
        return max;
    }
}