import java.util.Scanner;

class TyreProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int t = sc.nextInt(); // Number of test cases
            
            while (t-- > 0) {
                int n = sc.nextInt(); // Number of bikes
                int m = sc.nextInt(); // Number of cars
                
                int totalTyres = (n * 2) + (m * 4);
                System.out.println(totalTyres);
            }
        }
        
        sc.close();
    }
}
