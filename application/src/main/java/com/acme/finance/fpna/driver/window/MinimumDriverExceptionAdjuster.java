package com.acme.finance.fpna.driver.window;

public record MinimumDriverExceptionAdjuster(double minimum) implements DriverExceptionModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DriverException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
