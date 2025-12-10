import java.util.Arrays;

public class squareUpPatternHL {

    public static String squareUp (int n){
        int[] arr = new int[n*n];
        int num = 0, currentNum;

        // n shows us the number OF GROUPS and the number of INDEXES in a GROUP

        for (int i = 0; i < arr.length; i++){
            // Each group's last index + 1 is a multiplier of n.
            if ((i+1) % n == 0) {
                num++; // keeps track of the last number in a GROUP
                currentNum = num; // used to get the other numbers in a GROUP

                // Starts from the last index of a group and goes down until it has left the group
                for (int j = i; j > i - n ; j--) {
                    // i - n gives us the number that's out of bounds for a GROUP
                    if (currentNum > 0){
                        arr[j] = currentNum;
                        currentNum--;
                    }else{
                        arr[j] = currentNum;
                    }
                }
            }
        }
        return Arrays.toString(arr);
    }

    public static void main(String[] args) {

        System.out.println(squareUp(2));
        System.out.println(squareUp(3));
        System.out.println(squareUp(4));

    }
}
