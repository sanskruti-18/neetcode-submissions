class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;
        int left = 0;
        int right = n*m-1;
        while(left<=right) {
            int mid = left + (right-left)/2;
            int row = mid/m;
            int col = mid%m;
            int midVal = matrix[row][col];
            if(target==midVal) return true;
            else if(target<midVal) right = mid-1;
            else left = mid+1;
        }
        return false;
    }
}
