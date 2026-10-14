package com.acme.finance.investor.nav.checkpoint;

public record MinimumNavThresholdAdjuster(double minimum) implements NavThresholdStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NavThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
