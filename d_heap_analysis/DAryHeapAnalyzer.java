import java.util.Random;

class DAryHeapAnalyzer {
    
    public int HEAP_MAX_IDX = 0;
    // instance variables 
    public int d;
    public int[] array;
    public int heap_size;
    public int comparisons = 0;
    public int copies = 0;
    
    /**
     * check_data 
     * 
     * size - size of array to create
     * name - name of array to create
     * 
     * the function create a given size array with random numbers between 0-1023
     * then create a binary heap out of it and the she uses print_DHeap_data to 
     * compare how many comparisons and copies of elements were made during HEAPSORT 
     * at order of d and print results
     * 
     * @param size size of random array
     * @param name name of random array
     */
    public void check_data(String name,int size)
    {
        Random rand = new Random();
        int[] rand_array = new int[size];
        for(int i = 0 ; i < size ; i++) // update each element in array with random number
            rand_array[i] = rand.nextInt(1024);
        
        System.out.println(name +" array:");
        
        print_DHeap_data(2,rand_array.clone());
        print_DHeap_data(3,rand_array.clone());
        print_DHeap_data(4,rand_array.clone());
        print_DHeap_data(5,rand_array.clone());
        
        System.out.println();
    }
    
    /**
     * the function do heapsort with HEAPSORT on given heap and prints amount of 
     * copies and comparisons made
     * 
     * @param d order of d ary heap to sort
     * @param arr max d ary heap to sort
     */
    public void print_DHeap_data(int d, int[] arr)
    {
        final int copies = 0;
        final int comparisons = 1;
        
        int[] data = HEAPSORT(arr, d); //sort d ary heap and print result
        System.out.println("d ary is "+ d + " , copies = " + data[copies] + 
            ", comparisons = " + data[comparisons]);
    }
    
    // methods
    /**
     * gets the index of child
     * 
     * @param child_number the number of child to return
     * @param i the index of the parent
     * 
     * @return index of the child
     */
    public int Child(int child_number, int i)
    {
        return d*(i+1) - (d-1) + child_number-1;
    }
    
    /**
     * gets the index of parent
     * 
     * @param i the index of the child 
     * 
     * @return index of the parent
     */
    public int Parent(int i)
    {
        return ((i+1) + d-2) /d -1;
    }
    
    /**
     * swap 2 elements's location in the d ary heap
     * 
     * @param first to switch locations with second
     * @param second to switch locations with first
     */
    public void swap(int first, int second)
    {
        copies += 2; // document copies made
        int tmp = array[first]; // swap locations
        array[first] = array[second];
        array[second] = tmp;
    }
    
    /**
     * the method sort array in heapsort algorithm, first in use build_max_heap to create max
     * d ary heap the it use d_max_heapify to find max of heap and put it at the and of 
     * array then it raudce the heap_size of the heap to maintain order, and at the and
     * array is sorted
     * 
     * @param _d order of d ary heap to sort
     * @param arr max d ary heap to sort
     * 
     * @return array with the numbers of copies and comparisons made during heapsort
     */
    public int[] HEAPSORT(int[] arr,int _d)
    {
        array = arr;
        d=_d;
        copies = 0; // reset copies made
        comparisons = 0; // reset comparisons made
        build_max_heap(); // create d ary heap out of array
        for(int i = heap_size; i >= 1; i--) // sort heap to sorted array
        {
            swap(0,i);
            heap_size--;
            d_max_heapify(0);
        }
        heap_size = array.length-1;
        int[] data = {copies,comparisons};
        return data; 
    }
    
     /**
     * the method sort array to create max d ary heap by using the method d_max_heapify
     * to sort it and using Parent method to sort all non leafs
     */
    public void build_max_heap()
    {
        heap_size = array.length -1;
        for(int i = Parent(heap_size); i >= 0 ; i--) //sort all non leafs
            d_max_heapify(i);
    }
    
    /**
     * the method is checking if the element in index i need to move down in the heap and 
     * move it accordingly until it reach to leaf level or the the child is smaller than him,
     * also using Child method to know the children index
     * 
     * @param i index of element to sort
     */
    public void d_max_heapify(int i)
    {
        int max_idx = i; 
        for(int k = 1; k <= d; k++) // search for the biggest child
        {
            comparisons++; // document comparisons made
            if(Child(k,i) <= heap_size && array[Child(k,i)] > array[i]) // found bigger child
            {    
                comparisons++; // document comparisons made
                if (array[Child(k,i)] > array[max_idx]) // save biggest child index
                    max_idx = Child(k,i);
            }
        }
        if(max_idx != i) // check if found a bigger child then swap and check new location 
        {
            swap(i,max_idx);
            d_max_heapify(max_idx);
        }
    }
}




