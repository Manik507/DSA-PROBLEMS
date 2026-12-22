import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
        int num=2;
        for(int i=0;i<n;i++)
        {
            System.out.print(num+" ");
            num+=2;
        }
        sc.close();
    }
}