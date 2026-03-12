import java.util.*;

public class NextGenLearnDSA {

    static Scanner sc = new Scanner(System.in);

   static void line() {
    for(int i=0;i<60;i++) System.out.print("─");
    System.out.println();
}

static void dline() {
    for(int i=0;i<60;i++) System.out.print("═");
    System.out.println();
}

    static void pause() {
        System.out.print("\nPress ENTER to continue...");
        try { System.in.read(); } catch (Exception e) {}
    }

    public static void main(String[] args) {
        while (true) {
            dline();
            System.out.println("NEXGEN LEARN DSA TERMINAL");
            dline();
            System.out.println("1 Searching");
            System.out.println("2 Sorting");
            System.out.println("3 Linked List");
            System.out.println("4 Stack & Queue");
            System.out.println("5 Hashing");
            System.out.println("6 MediCare Simulation");
            System.out.println("0 Exit");
            System.out.print("Choose : ");

            switch (sc.nextLine()) {
                case "1": menuSearching(); break;
                case "2": menuSorting(); break;
                case "3": demoLinkedList(); break;
                case "4": demoStackQueue(); break;
                case "5": demoHashing(); break;
                case "6": menuMediCare(); break;
                case "0": return;
            }
        }
    }

    // SEARCHING
    static void menuSearching() {

        int[] arr = {2,5,8,12,16,23,38,45};

        System.out.println("Array : " + Arrays.toString(arr));
        System.out.print("Target : ");
        int t = Integer.parseInt(sc.nextLine());

        int res = binarySearch(arr,t);

        if(res==-1) System.out.println("Not Found");
        else System.out.println("Found at index "+res);

        pause();
    }

    static int binarySearch(int[] arr,int target){

        int low=0;
        int high=arr.length-1;

        while(low<=high){

            int mid = low + (high-low)/2;

            if(arr[mid]==target) return mid;

            if(arr[mid]<target) low=mid+1;
            else high=mid-1;
        }
        return -1;
    }

    // SORTING
    static void menuSorting(){

        int[] a = {64,25,12,22,11};

        System.out.println("Before : "+Arrays.toString(a));

        bubbleSort(a);

        System.out.println("After : "+Arrays.toString(a));

        pause();
    }

    static void bubbleSort(int[] a){

        for(int i=0;i<a.length-1;i++){

            boolean swapped=false;

            for(int j=0;j<a.length-i-1;j++){

                if(a[j]>a[j+1]){
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                    swapped=true;
                }
            }

            if(!swapped) break;
        }
    }

    // LINKED LIST
    static class Node{
        int data;
        Node next;
        Node(int d){data=d;}
    }

    static void demoLinkedList(){

        Node head=null;

        head=insertFront(head,10);
        head=insertFront(head,20);
        head=insertFront(head,30);

        display(head);

        pause();
    }

    static Node insertFront(Node head,int d){

        Node n=new Node(d);
        n.next=head;
        return n;
    }

    static void display(Node head){

        while(head!=null){
            System.out.print(head.data+" -> ");
            head=head.next;
        }
        System.out.println("null");
    }

    // STACK QUEUE
    static void demoStackQueue(){

        Deque<Integer> stack=new ArrayDeque<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Pop : "+stack.pop());
        System.out.println("Peek : "+stack.peek());

        Queue<String> q=new LinkedList<>();

        q.add("Rahul");
        q.add("Priya");

        System.out.println("Serve : "+q.poll());

        pause();
    }

    // HASHING
    static void demoHashing(){

        Map<String,Integer> map=new HashMap<>();

        map.put("DR1",500);
        map.put("DR2",700);

        map.put("DR1",map.get("DR1")+200);

        System.out.println(map);

        pause();
    }

    // MEDICARE
    static Queue<String> slots = new LinkedList<>(Arrays.asList("9AM","10AM","11AM"));
    static Deque<String> audit = new ArrayDeque<>();
    static Map<String,Integer> revenue = new HashMap<>();
    static LinkedList<String> records = new LinkedList<>();

    static void menuMediCare(){

        if(slots.isEmpty()){
            System.out.println("No slots");
            pause();
            return;
        }

        System.out.print("Patient : ");
        String p=sc.nextLine();

        System.out.print("Doctor : ");
        String d=sc.nextLine();

        System.out.print("Fee : ");
        int fee=Integer.parseInt(sc.nextLine());

        String slot=slots.poll();

        String rec=p+" "+d+" "+slot;

        records.add(rec);

        revenue.put(d,revenue.getOrDefault(d,0)+fee);

        audit.push(rec);

        System.out.println("Booked "+rec);

        pause();
    }
}