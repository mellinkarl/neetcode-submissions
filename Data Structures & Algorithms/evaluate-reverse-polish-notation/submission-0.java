class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String s : tokens) {
            switch (s) {
                case "+" -> {
                    if (stack.size() < 2) {
                        return -1;
                    }
                    int first = stack.pollLast();
                    int second = stack.pollLast();
                    stack.offer(first + second);
                }
                case "-" -> {
                    if (stack.size() < 2) {
                        return -1;
                    }
                    int first = stack.pollLast();
                    int second = stack.pollLast();
                    stack.offer(second - first);
                }
                case "*" -> {
                    if (stack.size() < 2) {
                        return -1;
                    }
                    int first = stack.pollLast();
                    int second = stack.pollLast();
                    stack.offer(first * second);
                }
                case "/" -> {
                    if (stack.size() < 2) {
                        return -1;
                    }
                    int first = stack.pollLast();
                    int second = stack.pollLast();
                    stack.offer(second / first);
                }
                default -> {
                    stack.offer(Integer.parseInt(s));
                }
            }
        }
        return stack.peek();
    }
}
