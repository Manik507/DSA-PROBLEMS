import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int d = sc.nextInt();
        int n = sc.nextInt();

        // code here
        for(int i=1;i<n;i++)
        {
            a+=d;
        }
        System.out.println(a);
    }
}
