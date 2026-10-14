package com.acme.finance.fpna.driver.summary;

public record MinimumGlobalDriverExceptionAdjuster(double minimum) implements GlobalDriverExceptionModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalDriverException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
