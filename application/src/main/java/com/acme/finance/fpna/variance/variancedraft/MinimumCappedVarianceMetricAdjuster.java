package com.acme.finance.fpna.variance.variancedraft;

public record MinimumCappedVarianceMetricAdjuster(double minimum) implements CappedVarianceMetricAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedVarianceMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
