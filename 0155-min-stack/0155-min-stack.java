// class MinStack {
//     Stack<Integer> s, m;

//     public MinStack() {
//         s = new Stack<>();
//         m = new Stack<>();
//     }
    
//     public void push(int value) {
//         s.push(value);
//         if (m.isEmpty()) m.push(value);
//         else m.push(Math.min(value, m.peek()));
//     }
    
//     public void pop() {
//         s.pop();
//         m.pop();
//     }
    
//     public int top() {
//         return s.peek();
//     }
    
//     public int getMin() {
//         return m.peek();
//     }
// }


class MinStack {
    private Node head;
    public void push (int x){
        if(head == null){
            head = new Node(x, x, null);
        }
        else {head = new Node(x, Math.min(x, head.min), head);
        }
    }
        public void pop(){
            head = head.next;
        }
        public int top(){
            return head.val;
        }
        public int getMin(){
            return head.min;
        }
        private class Node{
            int val;
            int min;
            Node next;
            private Node(int val, int min, Node next){
                this.val = val;
                this.min = min;
                this.next = next;
            }
        }
    }

    
   