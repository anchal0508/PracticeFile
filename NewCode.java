public class NewCode {

    // Making a node only
    static class DeQueNode {
       
            int data;
            DeQueNode next;
            DeQueNode prev;
 
    }

    // a class that has all functions
    static class deque {
        private DeQueNode head;
        private DeQueNode tail;

        // public deque() {
        //   head = tail = null;
        // }

        boolean isEmpty() {
            if (head == null)
                return true;
            return false;
        }
        int size()
        {
            // If list is not empty
            if (!isEmpty()) {
                DeQueNode temp = head;
                int len = 0;

                while (temp != null) {
                    len++;
                    temp = temp.next;
                }
                return len;
            }
            return 0;
        }

        void insertFirst(int element){
            DeQueNode temp = new DeQueNode();
            temp.data = element;

            if(head == null){
                head = tail = temp;
                temp.next = temp.prev = null;
            }
            else{
                head.prev = temp;
                temp.next = head;
                temp.prev = null;
                head = temp;
            }
        }


        void insertLast(int element){
            DeQueNode temp = tail;
            temp.data = element;
            if(head == null){
                head = tail = temp;
                temp.next = null;
                temp.prev = null;
            }
            else{
                tail.next = temp;
                temp.next = null;
                temp.prev = tail;
                tail = temp;
            }
        }



        //  end of deque function
    }

    public static void main(String[] args) {

    }
}