package com.acme.finance.cashmgmt.sweep.cycle;

public record MinimumSweepExceptionAdjuster(double minimum) implements SweepExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SweepException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
