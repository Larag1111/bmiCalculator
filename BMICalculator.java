public class BMICalculator {
    public static double calculateBmi(double weightKg, double heightMeters) {
        if (weightKg <= 0) {
            throw new IllegalArgumentException("Weight must be greater than 0.");
        }
        if (heightMeters <= 0) {
            throw new IllegalArgumentException("Height must be greater than 0.");
        }
        return weightKg / (heightMeters * heightMeters);
    }

    public static String bmiCategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        }
        if (bmi < 25.0) {
            return "Normal weight";
        }
        if (bmi < 30.0) {
            return "Overweight";
        }
        return "Obesity";
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java BMICalculator <weightKg> <heightMeters>");
            return;
        }

        try {
            double weightKg = Double.parseDouble(args[0]);
            double heightMeters = Double.parseDouble(args[1]);
            double bmi = calculateBmi(weightKg, heightMeters);
            System.out.printf("BMI: %.2f (%s)%n", bmi, bmiCategory(bmi));
        } catch (NumberFormatException ex) {
            System.out.println("Weight and height must be numbers.");
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
