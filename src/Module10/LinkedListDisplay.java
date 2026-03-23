package Module10;


    public class LinkedListDisplay {

        class Node {
            int data;
            Node next;

            Node(int data) {
                this.data = data;
                this.next = null;
            }
        }

        Node head;

        void display() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }

        public static void main(String[] args) {
            LinkedListDisplay list = new LinkedListDisplay();

            list.head = list.new Node(10);
            list.head.next = list.new Node(20);
            list.head.next.next = list.new Node(30);

            list.display();
        }
    }

