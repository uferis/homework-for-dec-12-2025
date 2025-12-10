public class MirrorEndsEx {

    public static String mirrorEnds(String text){
        int startIndex = 0, endIndex = text.length()-1;
        String result = "";
        for (int i = 0; i < text.length(); i++){
            if (text.charAt(startIndex) != text.charAt(endIndex)) {
                break;
            }
            result += text.charAt(i);
            startIndex++;
            endIndex--;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(mirrorEnds("abXYZba"));
        System.out.println(mirrorEnds("abca"));
        System.out.println(mirrorEnds("aba"));

        System.out.println(mirrorEnds("name"));
        System.out.println(mirrorEnds("lmaol"));
    }
}
