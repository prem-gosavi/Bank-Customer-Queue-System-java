import java.util.*;

public class CustomerQueue {
    public static void main(String[] args) {
        Queue<String> q = new LinkedList<>();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n=== Customer Service Queue System ===");
            System.out.println("1. Add Customer");
            System.out.println("2. Serve Customer");
            System.out.println("3. View Next Customer");
            System.out.println("4. Display All Customer");
            System.out.println("5. Check Queue is Empty");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter Customer name: ");
                    String name = sc.nextLine();

                    q.add(name);
                    System.out.println(name + " added to queue.");                
                    break;

                case 2:
                    if(q.isEmpty()){
                        System.out.println(" No Customer in queue ");
                    }else{
                        String served = q.remove();
                        System.out.println("Serving Customer : " + served);
                    }
                    break;

                case 3:
                    if(q.isEmpty()){
                        System.out.println("No customers in queue.");
                    }else{
                        System.out.println("Next Customer in Queue is " + q.peek());
                    }
                    break;

                case 4:
                    if(q.isEmpty()){
                        System.out.println("No Customers in Queue.");
                    }else{
                        System.out.println("Customers in Queue");

                        for(String customer : q){
                            System.out.println(customer);
                        }
                    }
                    break;

                case 5:
                    if(q.isEmpty()){
                        System.out.println("Queue is Empty");
                    }else{
                        System.out.println("Queue is Not Empty");
                    }
                break;

                case 6:
                    System.out.println("Thank You");
                    break;
            
                default:
                    System.out.println("Invalid Choice");
            }
            

        } while (choice != 6);

        sc.close();
    }
}
