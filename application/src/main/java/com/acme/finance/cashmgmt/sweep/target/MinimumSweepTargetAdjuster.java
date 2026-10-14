package com.acme.finance.cashmgmt.sweep.target;

public record MinimumSweepTargetAdjuster(double minimum) implements SweepTargetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SweepTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
