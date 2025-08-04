import java.util.*;
class Solution 
{
  public int calculate(String s) 
  {
    Stack<Integer> st = new Stack<>();
    int res = 0;
    int n = 0;
    int sign = 1;
    for (int i = 0; i < s.length(); i++) 
    {
      char c = s.charAt(i);
      if (Character.isDigit(c)) 
        n = 10 * n + (c - '0');
      else if (c == '+') 
      {
        res += sign * n;
        n = 0;
        sign = 1;
      } 
      else if (c == '-') 
      {
        res += sign * n;
        n = 0;
        sign = -1;
      } 
      else if (c == '(') 
      {
        st.push(res);
        st.push(sign);
        res = 0;
        sign = 1;
      } 
      else if (c == ')') 
      {
        res += sign * n;
        n = 0;
        res *= st.pop(); 
        res += st.pop();
      }
    }
    if (n != 0) 
      res += sign * n;
    return res;
  }
  public static void main(String[] args) 
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a mathematical expression:");
    String s = sc.nextLine();
    Solution sol = new Solution();
    System.out.println("Input: \"" + s + "\", Output: " + sol.calculate(s));
  }
}

