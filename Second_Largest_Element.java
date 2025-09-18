public class Second_Largest_Element
{
    public static void main(String[] args)
    {
        int [] arr={22,55,33,77,88,32};

        int first=0;
        int second=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>first)
            {
                second=first;
                first=arr[i];

            }
        }
        System.out.println(first+" "+second);
    }
}
