//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static int[] sizes = {1000, 100000, 10000000, 50000000};

    static TreeNode<Spot> root = null;
    static int count = 0;

    static void growTo(int target) {
        while (count < target) {
            root = BST.insert(root, Spot.randomSpot());   // static call, pass the tree in
            count++;
        }
    }

    public static void main(String[] args) {
        for (int i = 0; i < sizes.length; i++) {
            growTo(sizes[i]);
            long startTime = System.nanoTime();
            BST.insert(root, Spot.randomSpot());
            long endTime = System.nanoTime();
            long duration = ((endTime - startTime));
            IO.println("inserting into BST of size " + sizes[i] + " took " + duration + " nanoseconds.\n");
        }
    }
}
