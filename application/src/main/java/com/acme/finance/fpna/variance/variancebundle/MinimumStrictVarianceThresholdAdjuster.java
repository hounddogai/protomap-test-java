package com.acme.finance.fpna.variance.variancebundle;

public record MinimumStrictVarianceThresholdAdjuster(double minimum) implements StrictVarianceThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictVarianceThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
