package com.acme.finance.taxops.withholding.slot;

public record MinimumRollingWithholdingThresholdAdjuster(
        double minimum) implements RollingWithholdingThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingWithholdingThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
