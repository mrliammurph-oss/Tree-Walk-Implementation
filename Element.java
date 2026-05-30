public class Element{
    private Integer value;
    private Element parent;
    private Element lChild;
    private Element rChild;
    private int numChildren;

    public Element(Integer v){
        value= v;
    }

    public Integer getValue(){
        return(value);
    }

    public void insert(Element item) {
        numChildren++;

        Element directionElement;
        if(item.value>value){
            directionElement = rChild;
        } else {
            directionElement = lChild;
        }


        if(directionElement == null){
            item.parent = this;
            if(item.value>value) rChild = item;
            else lChild = item;
            return;
        }

        directionElement.insert(item);
    }

    public void treeWalk(Integer[] output, int index){
        if(!(lChild==null)){
            lChild.treeWalk(output, index);
            index += lChild.numChildren+1;
        }
        output[index] = value;
        if(!(rChild==null)) rChild.treeWalk(output, index+1);
    }
}