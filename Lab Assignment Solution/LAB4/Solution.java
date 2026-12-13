// Task 01
public class Task6 {
    public static int subTreeSum(BTNode root){
        if(root == null) return 0;
        return (int) root.elem + subTreeSum(root.left) + subTreeSum(root.right);
    }
    public static Integer subtractSummation( BTNode root ){
        if (root == null) return 0;
        return (Integer) (subTreeSum(root.left) - subTreeSum(root.right));
    }

}
