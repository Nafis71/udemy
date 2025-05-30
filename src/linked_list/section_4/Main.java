package linked_list.section_4;


public class Main {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList();
        linkedList.appendNode(4);
        linkedList.prependNode(3);
        linkedList.displayNodes();
        linkedList.removeNode(4);
        linkedList.displayNodes();
    }
}

