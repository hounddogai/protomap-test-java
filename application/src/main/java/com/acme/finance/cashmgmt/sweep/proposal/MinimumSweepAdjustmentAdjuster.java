package com.acme.finance.cashmgmt.sweep.proposal;

public record MinimumSweepAdjustmentAdjuster(double minimum) implements SweepAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SweepAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
