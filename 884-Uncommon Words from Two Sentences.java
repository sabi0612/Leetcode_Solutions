class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String[] a=s1.split(" ");
        String[] b=s2.split(" ");
        HashSet<String> set=new HashSet<>();
        for(int i=0;i<a.length;i++){
            int count=0;
            for(int j=0;j<a.length;j++){
                if(a[i].equals(a[j])){
                    count++;
                }
            }
            for(int j=0;j<b.length;j++){
                if(a[i].equals(b[j])){
                    count++;
                }
            }
            if(count==1){
                set.add(a[i]);
            }
        }
        for(int i=0;i<b.length;i++){
            int count1=0;
            for(int j=0;j<b.length;j++){
                if(b[i].equals(b[j])){
                    count1++;
                }
            }
            for(int j=0;j<a.length;j++){
                if(b[i].equals(a[j])){
                    count1++;
                }
            }
            if(count1==1){
                set.add(b[i]);
            }
        }
        return set.toArray(new String[0]);
    }
}