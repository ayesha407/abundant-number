/*import java.util.*;
class abundant{
	public static void main(String[] args)
	{ 
		int sum=0;
		int n=12;
		for(int i=1;i<n;i++)
		{
			if(12%i==0)
			{
			
				sum=sum+i;
			}
		}
			if(sum>12)
			{
				System.out.println("abundant");
			}
				else
				{
					System.out.println("no");
				}
			}
		}
*/

import java.util.*;
class abundant{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int max=0;
		while(n>0)
		{
			int dig=n%10;
			if(dig>max){
				max=dig;
			}
			n/=10;
		}
		System.out.print(max);
	}
}
		

