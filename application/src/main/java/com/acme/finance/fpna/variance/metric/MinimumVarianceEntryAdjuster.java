package com.acme.finance.fpna.variance.metric;

public record MinimumVarianceEntryAdjuster(double minimum) implements VarianceEntryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VarianceEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
