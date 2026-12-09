import java.util.*;
class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int right = st.pop();
                int left = st.pop();

                switch (token) {
                    case "+":
                        st.push(left + right);
                        break;
                    case "-":
                        st.push(left - right);
                        break;
                    case "*":
                        st.push(left * right);
                        break;
                    case "/":
                        st.push(left / right);
                        break;
                }
            } else {
                st.push(Integer.parseInt(token));
            }
        }

        return st.pop();
    }
}