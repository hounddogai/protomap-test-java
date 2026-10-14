package com.acme.finance.cashmgmt.pool.notice;

public record CapWeightedPoolBaselineAdjuster(double cap) implements WeightedPoolBaselineStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedPoolBaseline item, double value) {
        return Math.min(value, cap);
    }
}
