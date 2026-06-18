import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        System.out.println("Домашняя работа 9");

        System.out.println("Задача 1");

        int[] inputArray1 = {8000, 15000, 5000, 12000, 10000};
        float[] outputArray1 = new float[4];

        float sum = 0f;
        int maxPayment = 0;
        int minPayment = inputArray1[0];


        for (int payment : inputArray1) {
            if (maxPayment < payment) {
                maxPayment = payment;
            }

            if (minPayment > payment) {
                minPayment = payment;

            }

            sum += payment;

        }
        outputArray1[0] = sum;
        outputArray1[1] = maxPayment;
        outputArray1[2] = minPayment;
        outputArray1[3] = sum / inputArray1.length;

        System.out.println(Arrays.toString(inputArray1));
        System.out.println(Arrays.toString(outputArray1));

        System.out.println("Задача 2");

        int[] inputArray2 = {63500, 70120, 73000, 58700, 69300};
        float[] outputArray2 = new float[5];

        int indTwo = 0;
        float koeffTwo = 0.87f;

        for (int salary : inputArray2) {
            outputArray2[indTwo] = salary * koeffTwo;
            indTwo++;
        }

        System.out.println(Arrays.toString(inputArray2));
        System.out.println(Arrays.toString(outputArray2));

        System.out.println("Задача 3");

        int[] inputArray3 = {3500, 7120, 3000, 5700, 9300};
        boolean[] outputArray3 = new boolean[5];

        int indthree = 0;
        int border = 5000;

        for (int bonus : inputArray3) {
            if (bonus > border) {
                outputArray3[indthree] = true;
            } else {
                outputArray3[indthree] = false;
            }
            indthree++;
        }
        System.out.println(Arrays.toString(inputArray3));
        System.out.println(Arrays.toString(outputArray3));

        System.out.println("Задача 4");



        int[] inputArray4 = {3500, 7120, -3000, 5700, -300};
        boolean[] outputArray4 = new boolean[1];

        for (int balance : inputArray4) {
            if (balance < 0) {
                outputArray4[0] = false;
                break;
            } else {
                outputArray4[0] = true;
            }
        }
        System.out.println(Arrays.toString(inputArray4));
        System.out.println(Arrays.toString(outputArray4));

        System.out.println("Задача 5");

        int[] inputArray5 = {500_000, 712_000, -3000, 55700, -30000};
        boolean[] outputArray5 = new boolean[5];

        int indfive = 0;
        int profitMonth = 0;

        for (int profit : inputArray5) {
            if (profit > 0) {
                outputArray5[indfive] = true;
                profitMonth++;
            } else {
                outputArray5[indfive] = false;
            }
            indfive++;
        }
        System.out.println(Arrays.toString(inputArray5));
        System.out.println(Arrays.toString(outputArray5));
        System.out.println(profitMonth + " месяцев были прибыльными");

    }


}