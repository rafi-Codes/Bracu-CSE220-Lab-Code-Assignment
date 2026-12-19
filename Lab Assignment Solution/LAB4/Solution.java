// Task 01
private static int subTreeSum(BTNode root){
    if(root == null) return 0;
    return (int) root.elem + subTreeSum(root.left) + subTreeSum(root.right);
}
public static Integer subtractSummation( BTNode root ){
    if (root == null) return 0;
    return (Integer) (subTreeSum(root.left) - subTreeSum(root.right));
}

// Task 02    
public static Integer levelSum(BTNode root) {
    if (root == null) return 0;
    int value = (int) root.elem;
    return -value - levelSum(root.left) - levelSum(root.right);
}

// Task 03
public static void swapChild( BTNode root, int lvl, int M ){
    if (root == null) return;
    if (lvl == M) {
        return;
    }
    BTNode temp = root.left;
    root.left = root.right;
    root.right = temp;
    swapChild(root.left, lvl + 1, M);
    swapChild(root.right, lvl + 1, M);
}

//Task 04 
public static Integer rangeSum( BSTNode root, Integer low, Integer high ){
    if(root == null) return 0;
    else if(root.elem >= low && root.elem <= high){
        return root.elem + rangeSum(root.left, low, high) + rangeSum(root.right, low, high);
    }
    else if(root.elem < low){
        return rangeSum(root.right, low, high);
    }
    else{
        return rangeSum(root.left, low, high);
    }
}

// Task 05
private static int mirror(BSTNode node1, BSTNode node2) {
    if (node1 == null || node2 == null) return 0;
    return node1.elem + node2.elem + mirror(node1.left, node2.right)+ mirror(node1.right, node2.left);
}
public static Integer mirrorSum(BSTNode root) {
    if (root == null) return 0;
    return mirror(root.left, root.right);
}

// Task 06
private static Boolean isBST( BSTNode root, Boolean tillNow){
    if(root == null){
        return tillNow;
    }
    if(root.left == null || root.left.elem < root.elem){
        tillNow = tillNow && true;
    } if(root.right == null || root.right.elem > root.elem){
        tillNow = tillNow && true;
    } else{
        tillNow = tillNow && false;
    }
    return isBST(root.left, tillNow) && isBST(root.right, tillNow);
}
public static Boolean isBST( BSTNode root ){
    if(root == null){
        return false;
    }
    return isBST(root, true); 
}
