class Solution {
    public String[] findWords(String[] words) {
        String row0 = "qwertyuiop";
        String row1 = "asdfghjkl";
        String row2 = "zxcvbnm";
        List<String> list = new LinkedList<>();
        for(String word:words){
            int[] row  = new int[3];
            for(char ch:word.toLowerCase().toCharArray()){
                if(row0.indexOf(ch)!=-1)
                     row[0]=1;
                else if(row1.indexOf(ch)!=-1){
                    row[1] = 1;
                }
                else if(row2.indexOf(ch)!=-1){
                    row[2] = 1;
                }
            }
            int sum = row[0]+row[1]+row[2];
            if(sum==1)
              list.add(word);
        }
        String arr[] = new String[list.size()];
        int i=0;
        for(String word:list){
            arr[i++] = word;
        }
        return arr;
    }
}