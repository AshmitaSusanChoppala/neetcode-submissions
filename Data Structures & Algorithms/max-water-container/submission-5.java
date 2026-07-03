class Solution {
    public int maxArea(int[] heights) {
        int p = 0;
        int q = heights.length-1;
        int max = 0;

        while(p<q){
            int w = q-p;
            int h = Math.min(heights[p], heights[q]);
            int area = w*h;
            max = Math.max(area, max);

            if(heights[p]<heights[q]){
                p++;
            }
            else{
                q--;
            }
        }

        return max;
    }
}