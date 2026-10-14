package com.acme.finance.cashmgmt.sweep.bundle;

public record MinimumSweepClaimAdjuster(double minimum) implements SweepClaimAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SweepClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
