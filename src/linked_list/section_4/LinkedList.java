package linked_list.section_4;

public class LinkedList {
    Node headNode;
    Node tailNode;

    public LinkedList() {
        this.headNode = null;
        this.tailNode = null;
    }

    /// AppendNode callback appends a new node to the linked list
    public void appendNode(int data) {
        Node newNode = new Node(data);
        if (headNode == null) { //checking if the list is empty or not
            headNode = newNode;
            tailNode = newNode;
            return;
        }
        tailNode.next = newNode;
        tailNode = newNode;
    }

    ///  PrependNode callback prepends a new node to the beginning of the linked list.
    public void prependNode(int data) {
        Node newNode = new Node(data);
        if (headNode == null) {  //checking if the list is empty or not
            headNode = newNode;
            tailNode = newNode;
            return;
        }
        newNode.next = headNode;
        headNode = newNode;
    }

    ///  displayNodes callback prints all the nodes present in the linked list.
    public void displayNodes() {
        if (headNode == null) return;
        Node iteratorNode = headNode;
        while (iteratorNode != null) {
            System.out.println(iteratorNode.data);
            iteratorNode = iteratorNode.next;
        }
    }

    /// RemoveNode callback removed a node form the linked list
    public void removeNode(int data) {
        if (headNode == null) return;
        if (headNode.data == data) { // if matching node found in initial
            headNode = headNode.next;
            if (headNode == null) { // if no nodes are present
                tailNode = null;
            }
        }
        Node iteratorNode = headNode;
        while (iteratorNode.next != null) {
            if (iteratorNode.next.data == data) {
                iteratorNode.next = iteratorNode.next.next;
                if (iteratorNode.next == null) { // assigning iterator node as tail node in case we are deleting the last node
                    tailNode = iteratorNode;
                }
                return;
            }
            iteratorNode = iteratorNode.next;
        }
    }

}
