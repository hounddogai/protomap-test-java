package com.acme.finance.investor.distribution.threshold;

public record MinimumDistributionMetricAdjuster(double minimum) implements DistributionMetricFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DistributionMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
