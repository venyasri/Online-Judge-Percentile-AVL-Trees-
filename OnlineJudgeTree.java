import java.util.Locale;

class CountNode {
    int execMs;
    CountNode left, right;
    int size = 1; // Size of subtree rooted here

    CountNode(int t) {
        this.execMs = t;
    }
}

public class OnlineJudgeTree {

    static int sizeOf(CountNode n) {
        return n == null ? 0 : n.size;
    }

    /**
     * Number of submissions with execMs <= v. Runs in O(log n) time.
     */
    static int countLessOrEqual(CountNode root, int v) {
        int count = 0;
        CountNode cur = root;
        while (cur != null) {
            // TODO 1: If v < cur.execMs, descend left only
            if (v < cur.execMs) {
                cur = cur.left;
            } 
            // TODO 2: If v >= cur.execMs, accumulate left subtree + current node, then descend right
            else {
                count += sizeOf(cur.left) + 1;
                cur = cur.right;
            }
        }
        return count;
    }

    static double percentile(CountNode root, int myMs) {
        int n = sizeOf(root);
        if (n == 0) return 100.0;
        int better = countLessOrEqual(root, myMs - 1); // Strictly less than myMs
        return 100.0 * (n - better) / n;
    }

    static void printInorder(CountNode root) {
        if (root != null) {
            printInorder(root.left);
            System.out.print(root.execMs + " ");
            printInorder(root.right);
        }
    }

    // Helper method to reconstruct the final 11-node balanced tree structure manually
    static CountNode buildSampleTree() {
        CountNode root = new CountNode(120);
        
        root.left = new CountNode(85);
        root.right = new CountNode(180);
        
        root.left.left = new CountNode(65);
        root.left.right = new CountNode(95);
        root.right.left = new CountNode(150);
        root.right.right = new CountNode(200);
        
        root.left.left.right = new CountNode(75);
        root.left.right.left = new CountNode(90);
        root.left.right.right = new CountNode(110);
        root.right.right.right = new CountNode(240);
        
        recalculateSizes(root);
        return root;
    }

    static int recalculateSizes(CountNode n) {
        if (n == null) return 0;
        n.size = 1 + recalculateSizes(n.left) + recalculateSizes(n.right);
        return n.size;
    }

    public static void main(String[] args) {
        CountNode root = buildSampleTree();

        System.out.println("Inorder Traversal (11 Submissions):");
        printInorder(root);
        System.out.println("\n");

        int targetQuery = 100;
        int strictlyFaster = countLessOrEqual(root, targetQuery - 1);
        double pct = percentile(root, targetQuery);

        System.out.println("Submissions strictly faster than " + targetQuery + "ms = " + strictlyFaster);
        System.out.printf(Locale.US, "Percentile of " + targetQuery + "ms = %.2f%%\n", pct);
        
        System.out.println("\n...Program finished with exit code 0");
        System.out.println("Press ENTER to exit console.");
    }
}