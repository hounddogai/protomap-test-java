package com.acme.finance.fpna.variance.threshold;

public record PercentPrimaryVarianceThresholdAdjuster(double percent) implements PrimaryVarianceThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryVarianceThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
