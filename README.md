# OrderedGeneralTree

A Java implementation of an ordered general tree data structure using a first-child, next-sibling linked representation.

## Overview

This project implements a generic ordered general tree that supports hierarchical data organization. Each node can have any number of children, and children are ordered based on insertion sequence.

## Features

- **Generic Implementation**: Works with any data type using Java generics
- **Flexible Tree Operations**:
  - Add root element
  - Add child nodes to any position
  - Retrieve parent, children, and subtree information
  - Remove nodes with automatic child reorganization
- **Internal Representation**: Uses first-child/next-sibling pointers for memory efficiency
- **Tree Visualization**: Display tree structure in a readable dot-notation format

## Data Structure

The tree uses a linked node representation with the following fields:
- `element`: The data stored in the node
- `parent`: Reference to parent node
- `firstChild`: Reference to the first child
- `nextSibling`: Reference to next sibling

## Usage

```java
OrderedGeneralTree<String> tree = new OrderedGeneralTree<>();

// Add root
Position<String> root = tree.addRoot("A");

// Add children
Position<String> b = tree.addChild(root, "B");
Position<String> c = tree.addChild(root, "C");

// Add grandchildren
Position<String> e = tree.addChild(b, "E");

// Display tree
tree.displayTree();

// Remove node (children become children of parent)
tree.remove(b);
```

## Remove Behavior

When a node is removed:
- Its children are automatically promoted to become children of its parent
- Children maintain their relative order
- The root node cannot be removed
- Tree size is updated accordingly

## Example Output

```
--- TREE ---
A
. B
. . E
. . F
. C
. D
. . G

Size of the tree: 7
Root: A
Children of A: B C D

--- TREE AFTER DELETION ---
A
. E
. F
. C
. D
. . G

Size of the tree: 6
Children of A: E F C D
Parent of E: A
Parent of F: A
```

## Methods

### Tree Operations
- `Position<E> addRoot(E e)` - Adds root to empty tree
- `Position<E> addChild(Position<E> p, E e)` - Adds child to position p
- `E remove(Position<E> p)` - Removes node at position p
- `void displayTree()` - Prints tree structure

### Query Methods
- `int size()` - Returns number of nodes
- `Position<E> root()` - Returns root position
- `Position<E> parent(Position<E> p)` - Returns parent of p
- `Iterable<Position<E>> children(Position<E> p)` - Returns all children of p

## Files

- `OrderedGeneralTree.java` - Main tree implementation with Node class
- `Driver.java` - Test driver with usage examples
- `AbstractTree.java` - Abstract base class (required)
- `Position.java` - Position interface (required)

## Requirements

- Java 8 or higher
- AbstractTree and Position interface implementations

## Author

Created as an assignment implementation.

## License

This project is provided as-is for educational purposes.
