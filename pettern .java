class Test
{
    public static void main(String[] args)
    {
        for(int u = 1; u <= 5; u++)
        {
            for(int k = 1; k <= 5; k++)
            {
                if(k == 5 || u == 5 || k == 1 || u == 1)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}