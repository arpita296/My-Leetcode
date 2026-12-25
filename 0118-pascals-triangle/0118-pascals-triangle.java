import java.util.*;
class Solution {
    public List<Integer> generateRow(int n){
        int col=n,row=n;
        List<Integer>result=new ArrayList<>();
        long ans=1;
        result.add((int)ans);
        for(col=1;col<row;col++){
            ans=ans*(row-col);
            ans=ans/col;
            result.add((int)ans);
        }
        return result;
        
    }
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>>matrix=new ArrayList<>();
        for(int i=1;i<=numRows;i++){
            matrix.add(generateRow(i));
        }
        return matrix;
    }
}