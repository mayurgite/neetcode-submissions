class DLL {
    int val;
    DLL next;
    DLL prev;

    public DLL(int val) {
        this.val = val;
    }
}

class MyLinkedList {
    DLL head = null;
    DLL tail = null;
    int size = 0;

    public MyLinkedList() {}

    public int get(int index) {
        if (index < 0 || index >= size) return -1;
        DLL tmp = head;

        for (int i = 0; i < index; i++) {
            tmp = tmp.next;

        }

        return tmp.val;
    }

    public void addAtHead(int val) {
        DLL node = new DLL(val);

        if (head == null) {
            head = node;
            tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
        size++;
    }

    public void addAtTail(int val) {
        DLL node = new DLL(val);

        if (head == null) {
            System.out.println("Head is null, val = " + val);
            head = node;
            tail = node;
        } else {

            node.prev = tail;
            tail.next = node;
            tail = node;

        }
        size++;
    }

    public void addAtIndex(int index, int val) {
        if (index < 0 || index > size) return;
        if (index == 0) {
            addAtHead(val);
            return;
        }
        if (index == size) {
            addAtTail(val);
            return;
        }
        DLL tmp = head;

        for (int i = 0; i < index - 1; i++) {
            tmp = tmp.next;
        }

        DLL node = new DLL(val);

        node.next = tmp.next;
        node.prev = tmp;
        tmp.next.prev = node;
        tmp.next = node;
        size++;
    }

    public void deleteAtIndex(int index) {
        if (index < 0 || index >= size) return;
        if (index == 0) {
            head = head.next;
            if (head != null) head.prev = null;
            else tail = null;
        } else if (index == size - 1) {
            tail = tail.prev;
            if (tail != null) tail.next = null;
            else head = null;
        } else {
            DLL tmp = head;
            for (int i = 0; i < index; i++) {
                tmp = tmp.next;
            }
            tmp.prev.next = tmp.next;
            tmp.next.prev = tmp.prev;
        }
        size--;
    }
}
