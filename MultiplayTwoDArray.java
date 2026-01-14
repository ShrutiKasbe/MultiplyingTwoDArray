package scarray2;

public class MultiplayTwoDArray 
{
	public static void main(String[] args) {
		int A[][]= {{1,2,3},
				 	{2,3,4},
				 	{3,4,5}
		           };
		int B[][]= {{2,6,7},
				 	{8,9,6},
				 	{4,6,9}
	           };
		
		int C[][]= new int[3][3];
		
		for(int i = 0; i<A.length;i++)
		{
			for(int j = 0; j<A[0].length;j++)
			{ 	 
				C[i][j]=A[i][j]*B[i][j];
				System.out.print(C[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("Multiplay of Two D Array");
	}


}
