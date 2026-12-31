# Find Maximum Number in a Binary Tree (Recursive)

A Java implementation that finds the maximum integer value stored in a binary tree using depth-first recursion.

## Problem Statement

Given the root of a binary tree, find and return the maximum node value present in the tree.

### Constraints
- The number of nodes in the tree is in the range `[0, 10^5]`. (Note: The sample `main` method constructs a 6-node tree.)
- Node values can be negative, zero, or positive integers within the 32-bit signed `int` range (`Integer.MIN_VALUE` to `Integer.MAX_VALUE`).
- The tree is **not** assumed to be a Binary Search Tree (BST), so all nodes must be inspected.
- If the tree is empty (`root == null`), the recursive helper returns `Integer.MIN_VALUE`. Use an explicit null check at the caller level if you need to distinguish an empty tree from a node storing `Integer.MIN_VALUE`.

## Optimized Code

`TreeNode` is declared `private static` so `main` can instantiate nodes directly without needing an enclosing `Solution` instance.

```java
class Solution {
    private TreeNode root;

    // Static nested class avoids an implicit reference to the outer Solution instance
    private static class TreeNode {
        private int data;
        private TreeNode left;
        private TreeNode right;

        public TreeNode(int data) {
            this.data = data;
        }
    }

    /**
     * Recursively computes the maximum value in the subtree rooted at {@code current}.
     *
     * @param current root of the current subtree
     * @return maximum value in the subtree, or Integer.MIN_VALUE if {@code current} is null
     */
    public int findMaxNumber(TreeNode current) {
        // Base case: empty subtree contributes no valid candidate above Integer.MIN_VALUE
        if (current == null) {
            return Integer.MIN_VALUE;
        }

        int leftMax = findMaxNumber(current.left);
        int rightMax = findMaxNumber(current.right);

        // Combine current node value with the best values from both subtrees
        return Math.max(current.data, Math.max(leftMax, rightMax));
    }

    public static void main(String[] args) {
        Solution obj = new Solution();
        obj.root = new TreeNode(1);
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(10);
        obj.root.left.left = new TreeNode(4);
        obj.root.left.right = new TreeNode(5);
        obj.root.right.left = new TreeNode(6);

        int maxNumber = obj.findMaxNumber(obj.root);
        System.out.println("Max number from the tree: " + maxNumber);
    }
}

## Complexity Analysis

```
| Approach | Time Complexity | Space Complexity | Notes |
| :--- | :--- | :--- | :--- |
| **DFS Recursion (Post-order combine)** | O(n) | O(h) | Visits every node once. Call stack height `h` is O(log n) for balanced trees and O(n) for skewed trees. |

- **Time Complexity — O(n):** Each of the `n` nodes is visited once, and `Math.max` runs in O(1) time per node.
- **Space Complexity — O(h):** No extra heap data structures are allocated; memory usage comes strictly from the recursion call stack proportional to the tree height `h`.