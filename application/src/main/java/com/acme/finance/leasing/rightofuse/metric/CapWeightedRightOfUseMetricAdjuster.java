package com.acme.finance.leasing.rightofuse.metric;

public record CapWeightedRightOfUseMetricAdjuster(double cap) implements WeightedRightOfUseMetricAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedRightOfUseMetric item, double value) {
        return Math.min(value, cap);
    }
}
