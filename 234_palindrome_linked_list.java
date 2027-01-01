/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
    //    List<Integer> list = new ArrayList<>();
    //    ListNode temp = head;
    //    while(temp != null){
    //     list.add(temp.val);
    //     temp = temp.next;
    //    }
    //    int l = 0;
    //    int r = list.size()-1;
    //    while(l < r){
    //     if(!list.get(l).equals(list.get(r))){
    //         return false;
    //     }
    //     l++;
    //     r--;
    //    }
    //    return true;

        Stack<Integer> st = new Stack<>();
        List<Integer>val = new ArrayList<>();
        List<Integer>res = new ArrayList<>();
        ListNode temp = head;
        while(temp != null){
            st.push(temp.val);
            res.add(temp.val);
            temp = temp.next;
        }

        while(!st.isEmpty()){
            val.add(st.pop());
        }
        return val.equals(res);
    }
}