//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ListNode l1 = new ListNode(2, new ListNode(8, new ListNode(5)));
        ListNode l2 = new ListNode(1, new ListNode(3, new ListNode(6)));

        ListNode result = twoSums(l1, l2);
        System.out.print("Result: ");

        while (result != null){
            System.out.print(result.value);
            result = result.next;
        }
    }

    public static ListNode twoSums (ListNode l1, ListNode l2){
        ListNode dummyHead = new ListNode(0);
        ListNode current = dummyHead;
        int remainder = 0;

        while (l1 != null || l2 != null || remainder != 0){
            int value1 = (l1 != null) ? l1.value : 0;
            int value2 = (l2 != null) ? l2.value : 0;

            int sum = value1 + value2 + remainder;
            remainder = sum / 10;
            current.next = new ListNode (sum % 10);
            current = current.next;

            if(l1 != null) l1 = l1.next;
            if(l2 != null) l2 = l2.next;

        }
        return dummyHead.next;

    }
}