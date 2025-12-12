package p3;

public class P3_main {
	
	public static void main(String[]args) {
		int[]arr1= {1,2,3};
		int[]arr2= {2,3,4};
	System.out.println(elementwiseMultiply(arr1,arr2));
	}

	public static int[] elementwiseMultiply(int[] arr1, int[] arr2) {
	int[] result;
		if (arr1.length != arr2.length) {
			return int[] result = {};
		} else {
		result.length=arr1.length;
		 for(int i=0; i<=arr1.length-1; i++) {
			result[i] =arr1[i]*arr2[i];
		return int[] result;
		 }
		}
	return int[] result;
	}
}
