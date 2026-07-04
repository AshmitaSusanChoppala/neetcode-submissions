class Solution {
    public int countSeniors(String[] details) {
        int passengers = 0;
        for(int i=0; i<details.length; i++){
            String age = details[i].substring(11,13);
            if(Integer.parseInt(age)>60){
                passengers++;
            }
        }
        return passengers;
    }
}