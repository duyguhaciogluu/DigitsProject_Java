import java.util.Scanner; 
public class Digits {
        public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);       
        System.out.println("Digits Master Menu: ");
        System.out.println("1.Least significant digit");
        System.out.println("2.ith digit"); 
        System.out.println("3.Sum of digits ");
        System.out.println("4.Count digits ");
        System.out.println("5.Remove digitK ");
        System.out.println("6.Remove digit with value ");
        System.out.println("7.Generate random number");
        System.out.println("8.Reverse digits");
        System.out.println("9.Check palindrome");
        System.out.println("10.Quit");
        System.out.print("choose action to perform: ");
        int number = scn.nextInt();
        
        if(number == 1){
            System.out.print("enter a number: ");
            int N = scn.nextInt();
            System.out.print("the least significant digit is: ");
            System.out.println(digitZero(N));
        }
        else if(number == 2){
            System.out.print("enter a number: ");
            int N = scn.nextInt();
             System.out.println("enter i:");
             int i = scn.nextInt();
             System.out.print("the " + i + "th significant digit is: ");
             System.out.println(ithDigit(N,i));
        }
        else if(number == 3){
            System.out.print("enter a number: ");
            int N = scn.nextInt();
            System.out.print("The digit sum is calculated as: ");
            System.out.println(digitSum(N));
        }
        else if(number == 4){
            System.out.print("enter a number: ");
            int N = scn.nextInt();
            System.out.print("enter k: ");
             int k = scn.nextInt();
             System.out.print("The counts of the number of digits that are equal to k: ");
             System.out.println(digitCount(N,k));
        }
        else if(number == 5){
            System.out.print("enter a number: ");
            int N = scn.nextInt();
            System.out.print("enter k: ");
            int k = scn.nextInt();
            System.out.print("Removed digit: ");
            System.out.println(digitRemoveK(N,k));
        }
        else if(number == 6){
            System.out.print("enter a number: ");
           int N = scn.nextInt();
            System.out.print("enter k: ");
            int k = scn.nextInt();
            System.out.print("Removed all " + k + ": ");
            System.out.println(digitRemove(N,k));
        }
        else if(number == 7){
            System.out.print("enter k: ");
            int k = scn.nextInt();
            System.out.print("Random number: ");
            System.out.println(randomNumber(k));       
        }
        else if(number == 8){
            System.out.print("enter a number: ");
            int N = scn.nextInt();
            System.out.print("Reverse is found as: ");
             System.out.println(reverse(N));
        }
        else if(number == 9){ 
            System.out.print("enter a number: ");
            int N = scn.nextInt();
             isPalindrome(N);
             if(isPalindrome(N)){
                 System.out.print("This number is palindrome ");
             }
             else{
               System.out.print("This number is not palindrome! ");  
             }
             }
        else if(number == 10){
            System.out.println("OK! Good bye!"); 
    }
        else{
            return;
        }
    }
    public static int digitZero(int N){
        int least_significant_digit = N % 10;
        return least_significant_digit;
    }
    public static int ithDigit(int N , int i){
        int digit = 0;
       for(int j = 0; j <= i; j++){           
            digit = N % 10;
            N = N / 10;
        }
       return digit;
    }
    public static int digitSum(int N){
        int sum = 0;
        int digit = 0;
        while(N>0){
            digit = N % 10;
            N = N / 10; 
            sum += digit;
        }       
        return sum;
    }
        public static int digitCount(int N, int k){
            int count=0;
            while(N>0){
                int digit = N % 10;
                if(digit == k){
                  count++;
                }
                N = N / 10;
            }
            return count;
        }
        public static int digitRemoveK(int N, int k){
     int reverse_new_N = 0;
        for (int i = 0; N!=0; i++) {      
            int digit = N % 10;
            N = N / 10;     
            if (i == k) {
                continue;
            }
            else {     
                reverse_new_N = (reverse_new_N * 10) + digit;
            }
        }     
        int removed_N = 0;  
        int i=0;
        while(reverse_new_N!=0) {     
            removed_N = (removed_N * 10)+ (reverse_new_N % 10);
            reverse_new_N = reverse_new_N / 10;
            i++;
        }   
        return removed_N;
    }
        public static int digitRemove(int N, int k){
            int rev_number = 0;
            while(N!=0){
                int digit = N % 10;
                N =N / 10;
                if(digit == k){
                    continue;
                }
                else{
                    rev_number = (rev_number * 10) + digit;
                }
            }
            int removed_N = 0;  
        int i = 0;
        while(rev_number!=0) {     
            removed_N = (removed_N * 10)+ (rev_number % 10);
            rev_number = rev_number / 10;
            i++;
        }   
        return removed_N;    
        }
        public static int randomNumber(int k){   
               int N = (int) (Math.random()*(Math.pow(10, k)));
              return N;
               
        }
        public static int reverse(int N){
            int a = 0;
            while(N>0){
                int digit = N % 10;
                a = (a * 10) + digit;
                N =N / 10;               
            }
           return a;                    
        }
        public static boolean isPalindrome(int N){
           int palindrome = N;
           int reverse = 0;
          while(palindrome!=0){
               int remainder = palindrome%10;
               reverse = reverse * 10 + remainder;
               palindrome = palindrome/10;
            }
          if(N == reverse){
            return true;
            }
          else{
            return false;
        }
        }

        
}
