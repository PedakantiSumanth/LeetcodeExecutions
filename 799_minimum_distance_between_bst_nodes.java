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
    public int minDiffInBST(TreeNode root) {
        List<Integer>res = new ArrayList<>();
        
        inorder(root,res);
        int j = 1;
        int min = Integer.MAX_VALUE;
        for(int i =0;j<res.size();i++){
            int w = res.get(j)-res.get(i);
            min = Math.min(min,w);
            j++;
        }
        return min;
    }

    public void inorder(TreeNode root,List<Integer>res){
        if(root == null){
            return;
        }
        inorder(root.left,res);
        res.add(root.val);
        inorder(root.right,res);
    }
}