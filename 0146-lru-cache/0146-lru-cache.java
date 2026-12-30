class LRUCache {

    class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    HashMap<Integer, Node> map = new HashMap<>();

    Node head;
    Node tail;
    int capacity;

    public LRUCache(int capacity) {

        this.capacity = capacity;
        map = new HashMap<>();

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
    }

    // Remove node
    private void remove(Node node) {

        Node prevNode = node.prev;
        Node afterNode = node.next;

        prevNode.next = afterNode;
        afterNode.prev = prevNode;
    }

    // Insert immediately after head
    private void insert(Node node) {

        Node currAfterHead = head.next;

        head.next = node;

        node.next = currAfterHead;
        node.prev = head;

        currAfterHead.prev = node;
    }

    // Get operation
    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        remove(node);
        insert(node);

        return node.value;
    }

    // Put operation
    public void put(int key, int value) {

        if (map.containsKey(key)) {

            Node node = map.get(key);

            remove(node);

            node.value = value;

            insert(node);
        }
        else {

            if (map.size() == capacity) {

                Node lru = tail.prev;

                remove(lru);
                map.remove(lru.key);
            }

            Node newNode = new Node(key, value);

            insert(newNode);

            map.put(key, newNode);
        }
    }
}