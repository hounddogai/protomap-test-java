package com.acme.finance.taxops.nexus.adjustment;

public record MinimumDefaultNexusAdjustmentAdjuster(double minimum) implements DefaultNexusAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultNexusAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
