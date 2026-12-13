class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        char[] ch = s.toCharArray();

        for (int i = 0; i<ch.length; i++) {
            char newChar = ch[i];
            if (Character.isDigit(ch[i])) {
                newChar = (char)(ch[i-1] + Integer.valueOf(ch[i]+""));
                //System.out.println(newChar);
            }
            sb.append(newChar);
        }

        return sb.toString();
    }
}