public class Test {
    public static void main(String[] args) {
        int pass = 0;
        int fail = 0;
        BinarySearchTree tree = new BinarySearchTree();

        //list of values in the order they will be inserted
        Integer[] values = {10,9,14,13,5,7,12,2,8};

        //insert into tree
        for(Integer i:values){
            tree.insert(i);
        }

        //sort values - I can't be bothered to optimize this
        Integer[] sorted = new Integer[values.length];
        for(int i = 0; i<values.length; i++){
            Integer minIndex = 0;
            for(int j = 1; j<values.length; j++){
                if(values[j]<values[minIndex]){
                    minIndex = j;
                }
            }
            sorted[i] = values[minIndex];
            values[minIndex] = Integer.MAX_VALUE;
        }
        values = sorted;

        Integer[] output=tree.printout(true);

        for(int i = 0; i<values.length; i++){
            if(values[i] == output[i]) pass++;
            else fail++;
        }

        System.out.println("pass: " + pass + " fail: " + fail);
    }
}