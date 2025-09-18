public class Sentance_to_CamelCase
{
    public static String Cam(String str)
    {
        if(str==null || str.isEmpty() )
        {
            return " ";
        }
        StringBuilder result=new StringBuilder();
        boolean flag=true;

        for(char c: str.toCharArray())
        {
            if(c==' ')
            {
                flag=true;
            }
            else
            {
                if(flag)
                {
                    result.append(Character.toUpperCase(c));
                    flag=false;
                }
                else
                {
                    result.append(Character.toLowerCase(c));
                }
            }
        }

        return result.toString();
    }
    public static void main(String[] args)
    {
        String str1=" I am raj singh ";
        System.out.println(Cam(str1));
    }

}
