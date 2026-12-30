class MinStack {
    Stack<Integer> s, m;

    public MinStack() {
        s = new Stack<>();
        m = new Stack<>();
    }
    
    public void push(int value) {
        s.push(value);
        if (m.isEmpty()) m.push(value);
        else m.push(Math.min(value, m.peek()));
    }
    
    public void pop() {
        s.pop();
        m.pop();
    }
    
    public int top() {
        return s.peek();
    }
    
    public int getMin() {
        return m.peek();
    }
}