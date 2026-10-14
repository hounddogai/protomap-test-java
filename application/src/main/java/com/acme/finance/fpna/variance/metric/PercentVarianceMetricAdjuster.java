package com.acme.finance.fpna.variance.metric;

public record PercentVarianceMetricAdjuster(double percent) implements VarianceMetricFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VarianceMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
