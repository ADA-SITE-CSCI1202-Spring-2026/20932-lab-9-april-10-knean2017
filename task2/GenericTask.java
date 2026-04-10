public class GenericTask<T extends Number> {
    private T number;

    public GenericTask(T number) {
        this.number = number;
    }

    // b. Method to return the reciprocal
    public double reciprocal() {
        return 1.0 / number.doubleValue();
    }

    // c. Method to return the fractional part of a number
    public double fractionalPart() {
        return number.doubleValue() - Math.floor(number.doubleValue());
    }

    // d. Method to check the absolute value of two types (for example, Double and Float) to see if they are equal
    public static boolean areAbsoluteValuesEqual(Number num1, Number num2) {
        return Math.abs(num1.doubleValue()) == Math.abs(num2.doubleValue());
    }
    
}
