package com.acme.finance.cashmgmt.sweep.sweeppolicy;

public record MinimumLenientSweepPolicyAdjuster(double minimum) implements LenientSweepPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientSweepPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
