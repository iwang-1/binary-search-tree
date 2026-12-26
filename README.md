# binary-search-tree

[![CI](https://github.com/iwang-1/binary-search-tree/actions/workflows/ci.yml/badge.svg)](https://github.com/iwang-1/binary-search-tree/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/license-MIT-green.svg)](LICENSE)

A generic binary search tree in Java: ordered by a caller-supplied comparator, with a fixed capacity that throws `TreeIsFullException` when exceeded.

```bash
javac -d out $(find . -name '*.java')
java -cp out Main
```

Supports add, find, delete (including nodes with two children), min and max, in-order traversal through a callback, range extraction with `subTree(low, high)`, and the set of leaf values. Adding an existing key replaces its value. It also reports size, empty and full, prints itself in key order, and includes a `GetDataIntoArrays` callback that collects keys and values into lists. `test/Main.java` checks the main operations.
