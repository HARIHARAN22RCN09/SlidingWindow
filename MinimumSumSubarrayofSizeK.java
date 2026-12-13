package SlidingWindow;

public class MinimumSumSubarrayofSizeK {
    public static int findMin(int arr[] , int n){
	  int min=0;
	  for(int i=0;i<n;i++){
		 min+=arr[i];
	  }
	  //we have addtion of first three at the end of loop.
	  int left = 0;
	  int right =n;
	  int current = min;
	  while(left<=arr.length-n&&right<=arr.length-1){
		  int sum = current-arr[left]+arr[right];
		  current = sum;
		  if(min>sum){
			  min=sum;
		  }
		  left++;
		  right++;
	  }
	  return min;
	  
  }
}
