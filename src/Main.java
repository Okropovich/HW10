import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // Задача 1: Расчет статистики

        int[] inputArray1 = {4500, 12000, 8000, 3000, 15000};
        double[] outputArray1 = new double[4];

        double sum = 0;
        int max = inputArray1[0];
        int min = inputArray1[0];

        for (int payment : inputArray1) {
            sum += payment;
            if (payment > max) {
                max = payment;
            }
            if (payment < min) {
                min = payment;
            }
        }

        double average = sum / inputArray1.length;

        outputArray1[0] = sum;
        outputArray1[1] = max;
        outputArray1[2] = min;
        outputArray1[3] = average;

        System.out.println("InputArray1:  " + Arrays.toString(inputArray1));
        System.out.println("OutputArray1: " + Arrays.toString(outputArray1));

        System.out.println("----------------------------------------------------------");

        // Задача 2: Расчет налога (13%)

        int[] inputArray2 = {50000, 85000, 32000, 60000, 120000};
        double[] outputArray2 = new double[inputArray2.length];

        final double TAX_RATE = 0.13;
        int index2 = 0;

        for (int payment : inputArray2) {
            double tax = payment * TAX_RATE;
            outputArray2[index2] = tax;
            index2++;
        }

        System.out.println("InputArray2:  " + Arrays.toString(inputArray2));
        System.out.println("OutputArray2: " + Arrays.toString(outputArray2));

        System.out.println("----------------------------------------------------------");

        // Задача 3: Флаги для бонусов (> 5000 ₽)

        int[] inputArray3 = {3500, 7000, 5000, 9500, 1200};
        boolean[] outputArray3 = new boolean[inputArray3.length];

        final int BONUS_THRESHOLD = 5000;
        int index3 = 0;

        for (int bonus : inputArray3) {
            boolean isHighBonus = bonus > BONUS_THRESHOLD;
            outputArray3[index3] = isHighBonus;
            index3++;
        }

        System.out.println("InputArray3:  " + Arrays.toString(inputArray3));
        System.out.println("OutputArray3: " + Arrays.toString(outputArray3));

        System.out.println("----------------------------------------------------------");

        // Задача 4: Проверка просрочек (Быстрый выход)

        int[] inputArray4 = {1500, 2300, -100, 500, 1000};
        boolean[] outputArray4 = new boolean[1];

        boolean noArrears = true;

        for (int balance : inputArray4) {
            if (balance < 0) {
                noArrears = false;
                break;
            }
        }

        outputArray4[0] = noArrears;

        System.out.println("InputArray4:  " + Arrays.toString(inputArray4));
        System.out.println("OutputArray4: " + Arrays.toString(outputArray4));

        System.out.println("----------------------------------------------------------");

        // Задача 5: Подсчет рентабельных месяцев

        int[] inputArray5 = {100000, -5000, 80000, 20000, -15000};
        int[] outputArray5 = new int[1];

        int profitableMonths = 0;

        for (int profit : inputArray5) {
            if (profit > 0) {
                profitableMonths++;
            }
        }

        outputArray5[0] = profitableMonths;

        System.out.println("InputArray5:  " + Arrays.toString(inputArray5));
        System.out.println("OutputArray5: " + Arrays.toString(outputArray5));
    }
}