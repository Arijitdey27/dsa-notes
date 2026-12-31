class Solution{
    private TreeNode root;

    //implementation of tree structure

    private static class TreeNode{
        private int data;
        private TreeNode left;
        private TreeNode right;
        public TreeNode(int data){
            this.data=data;
        }
    }

    //implementation of find number with recursion

    public int findMaxNumber(TreeNode current){

        if(current==null)return Integer.MIN_VALUE;

        int result=current.data;
        int left=findMaxNumber(current.left);
        int right=findMaxNumber(current.right);

        if(left>result)result=left;
        if(right>result)result=right;

        return result;
    }

    public static void main(String[] args) {
        Solution obj=new Solution();
        obj.root = new TreeNode(1);
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(10);
        obj.root.left.left = new TreeNode(4);
        obj.root.left.right = new TreeNode(5);
        obj.root.right.left = new TreeNode(6);
        int maxNumber=obj.findMaxNumber(obj.root);
        System.out.println("Max number from the tree:"+maxNumber);
    }
}