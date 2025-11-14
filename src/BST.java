public class BST {

    public BSTNode root;

    public BST() {
        root = null;
    }   //End Constructor

    public BST(int A[]) {
        root = null;
        for (int a : A)
            insert(a);
    }   //End Constructor

    public BSTNode search(int key) {
        BSTNode tmp = root;
        while (tmp != null) {
            if (tmp.value == key)
                return tmp;
            else if (tmp.value > key)
                tmp = tmp.left;
            else
                tmp = tmp.right;
        }
        return null;
    }   //End search()

    public BSTNode insert(int key) {

        if (size() == 0) {
            root = new BSTNode(key);
            return root;
        }

        BSTNode tmp = root;
        BSTNode parent = null;

        while (tmp != null) {
            if (tmp.value == key) {return null;}
            else if (tmp.value < key) {
                parent = tmp;
                tmp = tmp.right;
            }
            else {
                parent = tmp;
                tmp = tmp.left;
            }
        }

        BSTNode newNode = new BSTNode(key);
        newNode.parent = parent;

        if (key < parent.value) {parent.left = newNode;}
        else {parent.right = newNode;}

        while (parent != null) {
            parent.size++;
            parent = parent.parent;
        }

        return newNode;

    }   //End insert()

    public boolean remove(int key) {

        BSTNode nodeToBeDeleted = search(key);

        if (nodeToBeDeleted == null) {return false;}

        if (nodeToBeDeleted.left != null && nodeToBeDeleted.right != null) {
            BSTNode maxNode = findMax(nodeToBeDeleted.left);
            nodeToBeDeleted.value = maxNode.value;
            nodeToBeDeleted = maxNode;
        }

        BSTNode parent = nodeToBeDeleted.parent;

        while (parent != null) {
            parent.size--;
            parent = parent.parent;
        }

        if (nodeToBeDeleted.left == null && nodeToBeDeleted.right == null) {removeLeaf(nodeToBeDeleted);}
        else {removeNodeWithOneChild(nodeToBeDeleted);}

        return true;

    }   //End remove()

    private void removeLeaf(BSTNode leaf) {

        if (leaf == root) {root = null;}
        else {
            BSTNode parent = leaf.parent;

            if (parent.left == leaf) {parent.left = null;}
            else {parent.right = null;}

            leaf.parent = null;
        }

    }   //End removeLeaf()

    private void removeNodeWithOneChild(BSTNode node) {

        BSTNode child;

        if (node.left != null) {
            child = node.left;
            node.left = null;
        }
        else {
            child = node.right;
            node.right = null;
        }

        if (node == root) {
            root = child;
            child.parent = null;
        }
        else {
            if (node.parent.left == node) {node.parent.left = child;}
            else {node.parent.right = child;}

            child.parent = node.parent;
            node.parent = null;
        }

    }   //End removeNodeWithOneChild()

    private static BSTNode findMin(BSTNode node) {
        if (null == node)
            return null;
        while (node.left != null)
            node = node.left;
        return node;
    }   //End findMin()

    private static BSTNode findMax(BSTNode node) {
        if (null == node)
            return null;
        while (node.right != null)
            node = node.right;
        return node;
    }   //End findMax()

    private static int getHeight(BSTNode node) {
        if (node == null)
            return 0;
        else
            return 1 + Math.max(getHeight(node.left), getHeight(node.right));
    }   //End getHeight()

    private void print(BSTNode node) {
        if (null != node) {
            System.out.print(node.toString() + " ");
            print(node.left);
            print(node.right);
        }
    }   //End print()

    public int getHeight() {
        return getHeight(root);
    }   //End getHeight()

    public void print() {
        print(root);
    }   //End print()

    public int size() {
        return root == null ? 0 : root.size;
    }   //End size()

}   //End Class