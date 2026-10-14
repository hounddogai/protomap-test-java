package com.acme.finance.credit.covenant.tier;

public record MinimumRollingCovenantThresholdAdjuster(double minimum) implements RollingCovenantThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingCovenantThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
