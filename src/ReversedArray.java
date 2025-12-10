import java.util.Arrays;

public class ReversedArray {

    public static String reverse3 (int[] arr){
        int[] reversedArr = new int[3]; // The last index is 2
        for (int i = 0; i <= 2; i++){
            reversedArr[2-i] = arr[i];
        }
        return Arrays.toString(reversedArr);
    }

    public static void main(String[] args) {

        System.out.println(reverse3(new int[]{1, 2, 3}));
        System.out.println(reverse3(new int[]{5, 11, 9}));
        System.out.println(reverse3(new int[]{7, 0, 0}));
    }
}
