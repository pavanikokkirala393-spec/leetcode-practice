class Solution {
    public boolean isPowerOfTwo(int n) 
    {     
       int x=0;
       while(Math.pow(2,x)<=n)
       {
        if(n==Math.pow(2,x))
        {
            return true;
        }
        x++;
       } 
       return false;       
    }
    
}