/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment3;

/**
 *
 * @author melihkaanmetek
 */
public class Driver {
//to see the general form of the tree and to test the methods we wrote
//we test it in the main of the driver class
//to keep the output consistent with the pdf, i did not test all possibilities in remove
//but in a larger tree with more elements, all of them work when tested
    public static void main(String[] args) {
//we create the tree object
        OrderedGeneralTree<String> myTree = new OrderedGeneralTree<>();
//we add the root: A
        Position<String> a = myTree.addRoot("A");
//we add the children of A: B, C, D
//we store the returned positions so we can add children under them as well
        Position<String> b = myTree.addChild(a, "B");
        Position<String> c = myTree.addChild(a, "C");
        Position<String> d = myTree.addChild(a, "D");
 
//we add the children of B: E, F
        Position<String> e = myTree.addChild(b, "E");
        Position<String> f = myTree.addChild(b, "F");
 
//we add the child of D: G
        Position<String> g = myTree.addChild(d, "G");
 
        System.out.println("\n--- TREE ---");
        myTree.displayTree();
        System.out.print("Children of A:  ");
        for (Position<String> child : myTree.children(a)) {
            System.out.print(child.getElement() + " ");
        }
        System.out.println();
        System.out.println("Size of the tree: " + myTree.size());
//root and parent test before deletion
        System.out.println("Root: " + myTree.root().getElement());
        System.out.println("Before deleting B, Parent of E : " + myTree.parent(e).getElement());
        System.out.println("Before deleting B, Parent of F : " + myTree.parent(f).getElement());
//we remove B
        myTree.remove(b);
//we display again to see how it looks
        System.out.println("\n--- TREE AFTER DELETION  ---");
        myTree.displayTree();
//root and parent test after deletion
        System.out.print("Children of A:  ");
        for (Position<String> child : myTree.children(a)) {
            System.out.print(child.getElement() + " ");
        }
        System.out.println();
        System.out.println("Size of the tree: " + myTree.size());
        System.out.println("Root: " + myTree.root().getElement());
        System.out.println("After deleting B, Parent of E : " + myTree.parent(e).getElement());
        System.out.println("After deleting B, Parent of F : " + myTree.parent(f).getElement());
//we cannot delete the root because it is given as a rule, so i did not test that either
    }
}
