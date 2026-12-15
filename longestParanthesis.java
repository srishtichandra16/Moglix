import java.util.Stack;
import java.util.Scanner;

public class Main {
    public static int lngestValidPrnthes(String s){
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int max_lngth = 0;

        for(int i = 0; i< s.length(); i++){
            if(s.charAt(i) == '('){
                stack.push(i);
            } else {
                stack.pop();
                if(stack.isEmpty()){
                    stack.push(i);
                }else{
                    int lngth = i - stack.peek();
                    max_lngth = Math.max(max_lngth, lngth);
                }
            }
        }
        return max_lngth;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = sc.nextLine();

        int result = lngestValidPrnthes(s);

        System.out.println("Length of longest valid parentheses: " + result);

        sc.close();
    }
}