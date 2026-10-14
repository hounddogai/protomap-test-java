package com.acme.finance.taxops.filing.manifest;

public record MinimumFilingTargetAdjuster(double minimum) implements FilingTargetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
