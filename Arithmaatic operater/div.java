import java.util.Scanner;


public class div {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        
        if (num % 2 == 0 && num % 3 == 0 ) {
        System.out.println("its divide both 3 and 2");
        }

        else {
            System.out.println("No num exist");
            
        }
    }
    
}
