import java.lang.reflect.Array;

public class array {
    public static void main(String[] args) {
        int[] arr = { 10, -5, 20, -8, 0 };

        int positiveCount = 0;
        int negativeCount = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 0) {
                positiveCount++;
            } else {
                negativeCount++;
            }

        }

        int[] positiveArr = new int[positiveCount];
        
        int[] negativeArr = new int[negativeCount];

        int pIndex = 0;
        int nIndex = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                positiveArr[pIndex++] = arr[i];
            } else {
                negativeArr[nIndex++] = arr[i];
            }
        }
  System.out.println("Elemets of positive array are:");

        for (int i = 0; i < positiveArr.length; i++) {
            System.out.print(positiveArr[i] + ",");

        }

        System.out.println();
        System.out.println("Elemets of positive array are:");

        for (int i = 0; i < negativeArr.length; i++) {
            System.out.print(negativeArr[i] + ",");

        }

    }
}