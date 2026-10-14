package com.acme.finance.fpna.variance.variancedraft;

public record PercentCappedVarianceMetricAdjuster(double percent) implements CappedVarianceMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedVarianceMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
