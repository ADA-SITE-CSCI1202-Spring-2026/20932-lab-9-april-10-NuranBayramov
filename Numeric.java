class Numeric<T extends Number> {

    T num;

    Numeric(T n) {
        num = n;
    }

    // return reciprocal
    double getReciprocal() {
        return 1 / num.doubleValue();
    }

    // return fractional part
    double getFraction() {
        double x = num.doubleValue();
        return x - (int)x;
    }

    // check if absolute values are equal
    boolean isAbsEqual(Numeric<?> other) {
        double a = num.doubleValue();
        double b = other.num.doubleValue();

        if (Math.abs(a) == Math.abs(b)) {
            return true;
        } else {
            return false;
        }
    }
}