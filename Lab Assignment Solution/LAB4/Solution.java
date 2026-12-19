// Task 01
public static int subTreeSum(BTNode root){
    if(root == null) return 0;
    return (int) root.elem + subTreeSum(root.left) + subTreeSum(root.right);
}
public static Integer subtractSummation( BTNode root ){
    if (root == null) return 0;
    return (Integer) (subTreeSum(root.left) - subTreeSum(root.right));
}

// Task 02
public static int level(BTNode root, BTNode node, int level) {
    if (root == null) return -1;
    if (root == node) return level;

    int leftLevel = level(root.left, node, level + 1);
    if (leftLevel != -1) return leftLevel;

    return level(root.right, node, level + 1);
}
    
public static Integer levelSum(BTNode root) {
    if (root == null) return 0;
    int value = (int) root.elem;
    return -value - levelSum(root.left) - levelSum(root.right);
}
