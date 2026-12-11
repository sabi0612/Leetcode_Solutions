class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> set=new HashSet<>();
        for(String e:emails){
            String localname=e.substring(0,e.indexOf("@"));
            String domainname=e.substring(e.indexOf("@"));
            if(localname.contains(".")){
                localname=localname.replace(".","");
            }
            if(localname.contains("+")){
                localname=localname.substring(0,localname.indexOf("+"));
            }
            set.add(localname+domainname);
        }
        return set.size();
    }
}