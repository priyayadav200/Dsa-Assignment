import java.util.HashSet;

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

public class lIntersection {

    // Intersection logic
    public static ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        HashSet<ListNode> set = new HashSet<>();

        ListNode temp = headA;
        while (temp != null) {
            set.add(temp);
            temp = temp.next;
        }

        temp = headB;
        while (temp != null) {
            if (set.contains(temp)) {
                return temp;
            }
            temp = temp.next;
        }

        return null;
    }

    
    public static void main(String[] args) {

        // Common part
        ListNode common = new ListNode(8);
        common.next = new ListNode(4);
        common.next.next = new ListNode(5);
        

        // List A: 1 → 9 → 1 → 2 → 4
        ListNode headA = new ListNode(4);
        headA.next = new ListNode(1);
       
        headA.next.next = common;

        // List B: 5 → 6 → 1->8 -> 4 -> 5
        ListNode headB = new ListNode(5);
        
        headB.next = new ListNode(6);
        headB.next.next = new ListNode(1);
        




        headB.next.next.next = common;

        ListNode result = getIntersectionNode(headA, headB);

        if (result != null)
            System.out.println("Intersected at: " + result.val);
        else
            System.out.println("No intersection");
    }
}
