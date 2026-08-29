import java.util.*;

public class Day1_BMICalculator {
    static String getBmiStatus(double bmi) {
        if (bmi < 18.5) return "Underweight";
        if (bmi < 25) return "Normal";
        if (bmi < 30) return "Overweight";
        return "Obese";
    }

    static void printWellnessReport(double[] heights, double[] weights) {
        System.out.println("\nPerson | Height(m) | Weight(kg) | BMI   | Status");
        for (int i = 0; i < heights.length; i++) {
            double bmi = weights[i] / (heights[i] * heights[i]);
            System.out.printf("%d      | %.2f      | %.2f      | %.2f | %s%n",
                    i + 1, heights[i], weights[i], bmi, getBmiStatus(bmi));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] heights = new double[10];
        double[] weights = new double[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Person " + (i + 1) + " height (m): ");
            heights[i] = sc.nextDouble();
            System.out.print("Person " + (i + 1) + " weight (kg): ");
            weights[i] = sc.nextDouble();
        }

        printWellnessReport(heights, weights);
        sc.close();
    }
}
