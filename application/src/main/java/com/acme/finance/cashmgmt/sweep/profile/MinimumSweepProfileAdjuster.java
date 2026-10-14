package com.acme.finance.cashmgmt.sweep.profile;

public record MinimumSweepProfileAdjuster(double minimum) implements SweepProfileAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SweepProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
