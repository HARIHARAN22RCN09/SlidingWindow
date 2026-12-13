package SlidingWindow;

public class MaxSumOfKelements {
    public static int findMax(int arr[] , int n){
	  int max=0;
	  for(int i=0;i<n;i++){
		 max+=arr[i];
	  }
	  //we have addtion of first three at the end of loop.
	  int left = 0;
	  int right =n;
	  int current = max;
	  while(left<=arr.length-n&&right<=arr.length-1){
		  int sum = current-arr[left]+arr[right];
		  current = sum;
		  if(max<sum){
			  max=sum;
		  }
		  left++;
		  right++;
	  }
	  return max;
	  
  }
  
}
