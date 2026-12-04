class solution {
public boolean isPowerOfThree(int n) 
    { 
        int x=0;
        while(Math.pow(3,x)<=n)
        {
            if(n==Math.pow(3,x))
            {
                return true;
            }
            x++;
        }
        return false;
    }
}