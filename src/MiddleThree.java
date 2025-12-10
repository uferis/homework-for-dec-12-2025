import java.util.Arrays;

public class MiddleThree {

    public static String midThree (int[] arr){
        int startIndex = 0, endIndex = arr.length-1;
        int[] result = new int[3];
        for (int i = 0; i < arr.length; i++){
            if(startIndex - endIndex == 0){
                result[0] = arr[i-1];
                result[1] = arr[i];
                result[2] = arr[i+1];
                break;
            }
            startIndex++;
            endIndex--;
        }

        return Arrays.toString(result);
    }

    public static void main(String[] args) {
        System.out.println(midThree(new int[] {1, 2, 3, 4, 5}));
        System.out.println(midThree(new int[] {8, 6, 7, 5, 3, 0, 9}));
        System.out.println(midThree(new int[] {1, 2, 3}));


    }
}
