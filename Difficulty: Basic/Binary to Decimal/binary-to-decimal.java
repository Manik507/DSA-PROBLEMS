class Solution {
    public int binaryToDecimal(String b) {
        // code here
        int c=0;
        int sum=0;
        for(int i=b.length()-1;i>=0;i--)
        {
            char n=b.charAt(i);
            if(n=='1')
            {
                double c1=Math.pow(2,c);
                int c2=(int)c1;
                sum+=c2;
            }
            c++;
        }
        return sum;
    }
}