# binary-search-tree

A generic binary search tree in Java: ordered by a caller-supplied comparator, with a fixed capacity that throws `TreeIsFullException` when exceeded.

```bash
javac -d out $(find . -name '*.java')
java -cp out Main
```

Supports add, find, delete (including nodes with two children), min and max, in-order traversal through a callback, range extraction with `subTree(low, high)`, and the set of leaf values. `test/Main.java` checks each of those.
