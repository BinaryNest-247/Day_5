import java.util.Scanner;

class TooManyItems {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int t = sc.nextInt();
            
            while (t-- > 0) {
                int n = sc.nextInt();
                
                int polybags = (n + 9) / 10;
                
                System.out.println(polybags);
            }
        }
        sc.close();
    }
}
