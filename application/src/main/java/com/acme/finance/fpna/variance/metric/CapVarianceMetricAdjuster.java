package com.acme.finance.fpna.variance.metric;

public record CapVarianceMetricAdjuster(double cap) implements VarianceMetricFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VarianceMetric item, double value) {
        return Math.min(value, cap);
    }
}
