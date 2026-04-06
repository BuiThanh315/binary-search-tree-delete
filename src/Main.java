//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    BST<Integer> tree = new BST<>();

    tree.insert(27);
    tree.insert(14);
    tree.insert(35);
    tree.insert(10);
    tree.insert(19);
    tree.insert(31);
    tree.insert(42);

    System.out.println("Duyệt Post-order:");
    tree.postOrder();
    System.out.println("\n----------------------------");

    tree.delete(10);
    tree.postOrder();
    System.out.println();

    tree.delete(35);
    tree.postOrder();
}
