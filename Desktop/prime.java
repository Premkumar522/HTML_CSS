class prime
{
public static void main(String[]args)
{
 int i,j,n;
n=100;
  for(i=2;i<100;i++)
     {
       for(j=2;i<i;j++)
         {
            if(i%j==0)
             { 
              System.out.println("it is not prime"+n);
              }
               else
               {
                 System.out.println(n);
                }
           } 
         }
     }
}