package com.acme.finance.fpna.variance.variancebundle;

public record PercentStrictVarianceThresholdAdjuster(double percent) implements StrictVarianceThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictVarianceThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
