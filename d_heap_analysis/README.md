# D-ary Heapsort Analysis

## Overview
This repository contains a Java implementation and empirical analysis of the **Heapsort** algorithm utilizing a **d-ary heap** data structure. 

A d-ary heap is a generalization of the standard binary heap, where each node can have up to `d` children (e.g., 3, 4, or 5) instead of just 2. The primary goal of this project is to analyze the trade-offs in algorithmic performance when modifying the value of `d`. Specifically, it measures how the number of children per node affects the total number of **element comparisons** and **memory copies (swaps)** during the sorting process.

## Features
* **Dynamic d-ary Heap:** Calculates parent and child indices dynamically based on the chosen degree `d`.
* **Empirical Testing Engine:** Automatically generates random arrays of various sizes (50, 100, and 200 elements).
* **Performance Tracking:** Sorts the arrays using different heap degrees (`d = 2, 3, 4, 5`) and precisely tracks the number of operations required for each configuration.

## How it Works
The core logic revolves around standard heapsort operations (`build_max_heap` and `max_heapify`), modified to support `d` branches. 
As `d` increases, the height of the heap decreases. A shallower tree means fewer swap operations are needed to bubble elements down. However, finding the maximum child among `d` nodes requires more comparisons at each level. This program outputs the raw data demonstrating this time-complexity trade-off in practice.

## How to Run
1. Clone the repository.
2. Compile the Java files:
   ```bash
   javac Main.java