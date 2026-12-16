class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        int front=0;
        int rear=s.length()-1;
        while (front < rear){
            if (!Character.isLetterOrDigit(s.charAt(front))){
                front++;
                continue;
            }
            if (!Character.isLetterOrDigit(s.charAt(rear))){
                rear--;
                continue;
            }
            if (s.charAt(front) != s.charAt(rear)){
                return false;
            }
            front++;
            rear--;
        }
        return true;

    }
}