class npettern
{
    public static void main(String[] args)
    {
        for(int a= 1; a <= 8; a++)
        {
            for(int k= 1; k <= 8; k++)
            {
                if(k == 1 || k == 8 || a == k)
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