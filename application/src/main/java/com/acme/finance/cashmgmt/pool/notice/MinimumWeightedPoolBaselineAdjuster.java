package com.acme.finance.cashmgmt.pool.notice;

public record MinimumWeightedPoolBaselineAdjuster(double minimum) implements WeightedPoolBaselineStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedPoolBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
