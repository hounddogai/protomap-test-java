package com.acme.finance.investor.distribution.threshold;

public record PercentDistributionMetricAdjuster(double percent) implements DistributionMetricFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DistributionMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
