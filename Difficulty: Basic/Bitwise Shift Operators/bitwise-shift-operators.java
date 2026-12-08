import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        // code here
        int ans;
        ans=a>>b;
        int ans2;
        ans2=a<<b;
        System.out.println(ans+" "+ans2);
    }
}