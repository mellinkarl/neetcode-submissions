class MinStack {
    Deque<Integer> stack;
    Deque<Integer> minStack;
    public MinStack() {
        this.stack = new ArrayDeque<>();
        this.minStack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        this.stack.offer(val);
        if (this.minStack.peekLast() == null || this.minStack.peekLast() >= val) {
            this.minStack.offer(val);
        }
    }
    
    public void pop() {
        int val = this.stack.pollLast();
        if (val == this.minStack.peekLast()) {
            this.minStack.pollLast();
        }
    }
    
    public int top() {
        return this.stack.peekLast();
    }
    
    public int getMin() {
        return this.minStack.peekLast();
    }
}
