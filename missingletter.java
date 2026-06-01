public class missingletter {
    public static void main(String args[])
    {
        int [] arr={ 1,2,4,5};
        int sum=0;
        int n = arr[0];
        for( int i =0;i<arr.length;i++){
            sum+=arr[i];
        if(arr[i]>n)
        {
            n=arr[i];

        }
    }
        int expected=n*((n+1)/2);
        int diff = expected - sum;
        System.out.println(diff);
    }
    
}
