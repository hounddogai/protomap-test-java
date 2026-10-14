package com.acme.finance.fpna.variance.notice;

public record MinimumDefaultVarianceEntryAdjuster(double minimum) implements DefaultVarianceEntryStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultVarianceEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
