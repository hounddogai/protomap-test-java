package com.acme.finance.investor.nav.recorditem;

public record MinimumWeightedNavExceptionAdjuster(double minimum) implements WeightedNavExceptionStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedNavException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
