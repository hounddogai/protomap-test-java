package com.acme.finance.fpna.variance.threshold;

public record MinimumPrimaryVarianceThresholdAdjuster(double minimum) implements PrimaryVarianceThresholdModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryVarianceThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
