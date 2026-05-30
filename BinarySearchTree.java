public class BinarySearchTree {
    private Element head;
    private int size;

    public BinarySearchTree(){}

    public void insert(Integer item){
        insert(new Element(item));
    }

    public void insert(Element item){
        size++;
        if(head == null){
            head = item;
        } else {
            head.insert(item);
        }
    }

    public void printout(){
        for(Integer i:printout(true)){
            System.out.println(i);
        }
    }

    public Integer[] printout(Boolean asArray){
        if(head==null) return(new Integer[0]);
        Integer[] output = new Integer[size];
        head.treeWalk(output,0);
        return(output);
    }
}