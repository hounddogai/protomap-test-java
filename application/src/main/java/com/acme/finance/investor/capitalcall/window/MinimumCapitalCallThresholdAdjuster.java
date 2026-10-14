package com.acme.finance.investor.capitalcall.window;

public record MinimumCapitalCallThresholdAdjuster(double minimum) implements CapitalCallThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CapitalCallThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
