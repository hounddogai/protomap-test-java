package com.acme.finance.taxops.filing.segment;

public record MinimumDefaultFilingThresholdAdjuster(double minimum) implements DefaultFilingThresholdModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultFilingThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
