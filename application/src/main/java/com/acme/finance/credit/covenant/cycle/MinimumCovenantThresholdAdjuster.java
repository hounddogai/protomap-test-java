package com.acme.finance.credit.covenant.cycle;

public record MinimumCovenantThresholdAdjuster(double minimum) implements CovenantThresholdFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CovenantThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
