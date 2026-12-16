public class MergedStrings {

    public String mergeStrings(String str1, String str2){

        StringBuilder outputString = new StringBuilder();

        for(int i=0;i<Math.max(str1.length(), str2.length());i++){
            if(i <= str1.length() - 1){outputString.append(str1.charAt(i));}
            if(i <= str2.length() - 1){outputString.append(str2.charAt(i));}
        }
        return outputString.toString();
    }
}

//patrick0990