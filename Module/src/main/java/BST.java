public record BST <T extends Comparable<T>> (TreeNode<T> root, int size) {

    public BST<T> insert(T value) {
        TreeNode<T> newRoot = insert(this.root, value);
        if (newRoot == root) {
            return this;
        }
        return new BST<>(newRoot, size + 1);
    }

    public static <T extends Comparable<T>> TreeNode <T> insert(TreeNode<T> tree, T val){
        if (tree == null){
            return new TreeNode<>(val, null, null);
        }
        int comp = val.compareTo(tree.value());
        if (comp == 0) {
            return tree;
        }
        else if  (comp < 0){
            TreeNode<T> newLeft = insert(tree.left(), val);
            return new TreeNode<>(tree.value(), newLeft, tree.right());
        }
        TreeNode<T> newRight = insert(tree.right(), val);
        return new TreeNode<>(tree.value(), tree.left(), newRight);
    }

    public BST<T> delete(T value) {
        if (!search(value)) return this;
        return new BST<>(delete(root, value), size - 1);
    }

    public static <T extends Comparable<T>> TreeNode <T> delete(TreeNode<T> tree, T val){
        if  (tree == null){
            return null;
        }
        int comp = val.compareTo(tree.value());
        if (comp > 0) {
            TreeNode<T> newRight = delete(tree.right(), val);
            return new TreeNode<>(tree.value(), tree.left(), newRight);
        }
        else if  (comp < 0){
            TreeNode<T> newLeft = delete(tree.left(), val);
            return new TreeNode<>(tree.value(), newLeft, tree.right());
        }
        if (tree.left() == null) return tree.right();
        if (tree.right() == null) return tree.left();

        TreeNode<T> meow = tree.right();
        while (meow.left() != null) meow = meow.left();
        return new TreeNode<>(meow.value(), tree.left(), delete(tree.right(), meow.value()));
    }

    public boolean search(T val) {
        TreeNode<T> node = root;
        while (node != null) {
            int comp = val.compareTo(node.value());
            if (comp == 0) return true;
            if (comp < 0) {
                node = node.left();
            } else {
                node = node.right();
            }
        }
        return false;
    }

    public T greatestLowerBound(T key) {
        TreeNode<T> meow = root;
        T best = null;
        while (meow != null) {
            int comp = key.compareTo(meow.value());
            if (comp == 0) return meow.value();
            if (comp < 0) {
                meow = meow.left();
            } else {
                best = meow.value();
                meow = meow.right();
            }
        }
        return best;
    }
}