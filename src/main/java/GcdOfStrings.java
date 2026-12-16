public class GcdOfStrings {

    public String gcdOfStrings(String str1, String str2){

        if(str1.length() < str2.length()) {gcdOfStrings(str2, str1);}

        for (int i = str2.length(); i > 0; i--) {
            if(str2.length() % i != 0) continue; //if str2.length is not divisible by i(prefixLength), then checking i is unnecessary
            String prefix = str2.substring(0, i);
            if(divideString(str1, prefix) && divideString(str2 , prefix)){
                return prefix;
            }
        }

        return "";

    }

    private boolean divideString(String str, String prefix){
        if(str.length() % prefix.length() != 0) return false;
        for (int i = 0; i < str.length(); i++) {
            if(str.charAt(i) != prefix.charAt(loopOverPrefix(str.length(), prefix.length(), i))){
                return false;
            }
        }

        return true;
    }

    private int loopOverPrefix(int greaterString, int shorterString, int iteration) {
        if (iteration <= shorterString) return iteration;

        int cycle = iteration / shorterString;
        return iteration - (cycle * shorterString);

    }

}
//thanks for user Kaduva, Hari from leetcode, for the str2.length % i approach tip
//patrick0990

